package com.spring.ai.using.search.common.util;

import com.spring.ai.using.search.common.constant.ExceptionMessage;
import com.spring.ai.using.search.common.exception.CustomException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ConfigurationException;
import org.modelmapper.MappingException;
import org.modelmapper.ModelMapper;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

/**
 * Generic object mapper used to convert between source and target types.
 */
@Component
@RequiredArgsConstructor
public class Mapper {

  private final Environment environment;
  private final ModelMapper modelMapper;

  public <T> T convert(final Object srcObj, final Class<T> targetClass) {
    try {

      return modelMapper.map(srcObj, targetClass);

    } catch (IllegalArgumentException argumentException) {

      throw new CustomException(
          environment.getProperty(ExceptionMessage.SOURCE_OR_DESTINATION_IS_NULL));

    } catch (MappingException | ConfigurationException runtimeException) {

      throw new CustomException(
          environment.getProperty(ExceptionMessage.INTERNAL_SERVER_ERROR),
          runtimeException.getMessage());
    }
  }
}
