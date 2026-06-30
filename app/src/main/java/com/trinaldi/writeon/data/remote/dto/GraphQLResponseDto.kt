package com.trinaldi.writeon.data.remote.dto

data class GraphQLResponseDto<T>(
  val data: T?,
  val errors: List<GraphQLErrorDto>?
)
