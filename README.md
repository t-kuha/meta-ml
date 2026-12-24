# meta-ml

meta-ml is a Yocto Project layer that provides recipes for machine learning libraries, inference engines, tools, and models.

It is compatible with Yocto Project Wrynose (6.0.x).

To use ExecuTorch, [meta-python-ai](https://github.com/zboszor/meta-python-ai.git) is required.

***

## Features

### Available libraries

- __ARM ComputeLibrary (ACL)__: v53.3.2
- __ARM NN__: v26.07
- __ExecuTorch__: v1.6.0
- __llama.cpp__: v1.2.0
- __ggml__: v1.3.0
- __oneDNN__: v3.14.2

#### Recipes for required dependencies

- __flatbuffers__: 24.3.25 (Required by ExecuTorch, compat version)

#### Rockchip RK3588 support.

- __ggml-rocket__: 320772147108a50630d6cbcb6cbf6e2d48cf68b2
- __rocket-userspace__: 12254e48d965abe50b643109f14f9e0f318eeac6
- __Kernel patches for rocket driver__: Backported from https://github.com/gregordinary/patches


### Available models

#### For llama

- __gemma-4-E2B-it-GGUF model__: https://huggingface.co/unsloth/gemma-4-E2B-it-GGUF
- __Qwen3.5-4B-UD-Q4_K_XL model__: https://huggingface.co/unsloth/Qwen3.5-4B-GGUF
- __SmolVLM-256M-Instruct-Q8_0 model__: https://huggingface.co/ggml-org/SmolVLM-256M-Instruct-GGUF

***

## Customizing for each recipe using .bbappend files

### ggml

The ggml recipe automatically enables Vulkan and OpenCL support if `DISTRO_FEATURES` includes `vulkan` and `opencl`. 
When you want to enable or disable Vulkan and OpenCL support, you should override `PACKAGECONFIG` using a `.bbappend` file.

__Available options:__ vulkan (automatically enabled), opencl (automatically enabled), openmp (enabled by default), cpu-repack (enabled by default).

### arm-compute-library

When you want to customize build options, you should override `PACKAGECONFIG` using a `.bbappend` file.

__Available options:__ Werror, examples (enabled by default), tests, cppthreads (enabled by default), openmp (enabled by default), asserts.

The default build uses the "armv8-a" ISA. It can be overridden by ACL_TARGET_ISA using a `.bbappend` file.

### armnn

When you want to customize build options, you should override `PACKAGECONFIG` using a `.bbappend` file.

__Available options:__ neon (enabled by default), unit-tests, tests, ref (enabled by default), shared.

### onednn

When you want to customize build options, you should override `PACKAGECONFIG` using a `.bbappend` file.

__Available options:__ example, tests, verbose, training (enabled by default), concurrentexec, experimental, jitprof (enabled by default), devmode.

## Note

The armnn and arm-compute-library recipes are reused from meta-arago-extras.

The original recipes are licensed under the MIT license.
