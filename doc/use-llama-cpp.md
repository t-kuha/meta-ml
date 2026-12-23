# How to use llama-cpp with meta-ml

Use `llama-cli` to run llama.cpp from the command line that is included in the `llama-cpp-tools` package.
Install `llama-cpp-services` to start `llama-server` at boot with systemd.
The `llama-cpp` package itself contains the runtime libraries.

## Enable meta-ml

This layer targets Yocto Project 6.0 (Wrynose). In an existing OE-Core build,
append `meta-ml` to `BBLAYERS` in `conf/bblayers.conf`. Replace
`/path/to/meta-ml` with the absolute path to your checkout.

```bitbake
BBLAYERS += "/path/to/meta-ml"
```

llama.cpp does not require `meta-python-ai`. 
If you use an RK3588 board, see the [Rockchip setup](#use-the-rockchip-rk3588-npu).

## Run llama.cpp from the command line

If you want to use llama commands on the target, install the tools and the model to your target image.

```bitbake
IMAGE_INSTALL:append = " llama-cpp-tools gemma-4-e2b-it-q3-k-m"
```

It installs with Gemma 4 E2B model to image.

The tools include `llama-cli`, `llama-bench` and the `llama-server` executable
for manual use. Run a single prompt on the target with the packaged model.

```sh
llama-cli -m /usr/share/gguf/gemma-4-e2b-it-q3-k-m/gemma-4-E2B-it-Q3_K_M.gguf \
    -c 4096 -n 64 --single-turn -p "What is the Yocto Project?"
```

## Run llama-server as a systemd service

If your image uses systemd, add this line to your image recipe or `conf/local.conf`.

```bitbake
IMAGE_INSTALL:append = " llama-cpp-services"
```

This installs `llama-server.service`, `llama-cpp-tools`, the default Gemma model and its configuration.
To serve Qwen instead, add this setting to `llama-cpp_%.bbappend` or `conf/local.conf`.

```bitbake
LLAMA_DEFAULT_MODEL_PN = "qwen3.5-4b-ud-q4-k-xl"
```

| Model | Package name for `LLAMA_DEFAULT_MODEL_PN` |
| --- | --- |
| Gemma 4 E2B IT (default) | `gemma-4-e2b-it-q3-k-m` |
| Qwen3.5 4B | `qwen3.5-4b-ud-q4-k-xl` |
| SmolVLM 256M Instruct (includes the vision projector) | `smolvlm-256m-instruct-q8-0` |

You can 	include multiple models in one image. Select only one server
model with `LLAMA_DEFAULT_MODEL_PN` because all server configurations share
the same file paths. The service pulls in `<model>-llama-server` and
`<model>-extra`, which provide `/etc/default/llama-server` and
`/etc/default/llama-server-extra`. The service reads the extra file last.

The supplied configurations listen on all IPv4 interfaces on port 8080.
For local access only, set `LLAMA_ARG_HOST=127.0.0.1` in
`/etc/default/llama-server` and restart the service. 
By default, llama-server accepts remote connections.

## Use the Rockchip RK3588 NPU

With `meta-rockchip`, llama.cpp can use the RK3588 neural processing unit
(NPU) through the [GGML Rocket backend](https://github.com/gregordinary/ggml-rocket).
Rocket can offload matrix multiplications and attention while processing
the prompt (prefill). The CPU handles token generation and short prompts.
The `ggml-rocket` recipe builds the backend against `rocket-userspace`.

Use the community version of [meta-rockchip](https://git.yoctoproject.org/meta-rockchip).

When you enable `meta-rockchip`, BitBake picks up the
`linux-yocto` 6.18 append file from `meta-ml`. It patches the
Rocket driver and configures it as a kernel module for Rockchip machines.
This setup has been tested on `nanopc-t6`.

```bitbake
IMAGE_INSTALL:append = " kernel-module-rocket"
```

### NPU support for the systemd service

On machines with the `rk3588` override, each model's `-extra` package
pulls in `ggml-rocket`. The settings in `/etc/default/llama-server-extra`
override the CPU default with `LLAMA_ARG_DEVICE=ROCKET`. Make sure the
service user can access `/dev/accel/accel0`.

### NPU support for the command line

Add the backend alongside the tools and model in your image recipe or `conf/local.conf`.

```bitbake
IMAGE_INSTALL:append = " ggml-rocket"
```

On the target, check that `ROCKET` appears in the device list, then run
the Gemma example. The `--no-repack` flag lets the NPU use the quantized
weights. The `-ngl 0` option keeps model layers off the GPU while GGML
dispatches supported operations to the NPU.

```sh
export GGML_BACKEND_PATH=/usr/lib/libggml-rocket.so
llama-cli --list-devices
llama-cli -m /usr/share/gguf/gemma-4-e2b-it-q3-k-m/gemma-4-E2B-it-Q3_K_M.gguf \
    --device ROCKET --no-repack -ngl 0 -c 4096 -n 64 --single-turn \
    -p "Explain how the Yocto Project builds a Linux image for an embedded board and describe the roles of layers, recipes and packages."
```

