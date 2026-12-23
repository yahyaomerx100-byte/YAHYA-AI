cmake_minimum_required(VERSION 3.22.1)

project("yahya_llama")

add_library(
    yahya_llama
    SHARED
    yahya_llama.cpp
)

find_library(
    log-lib
    log
)

target_link_libraries(
    yahya_llama
    ${log-lib}
)
