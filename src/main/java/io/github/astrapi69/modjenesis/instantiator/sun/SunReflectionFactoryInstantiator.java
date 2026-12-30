/*
 * Copyright 2006-2023 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 * This file is a modified copy of the one in Objenesis, https://github.com/easymock/objenesis.
 * Asterios Raptis changed it for modjenesis; the file NOTICE names the changes.
 */
package io.github.astrapi69.modjenesis.instantiator.sun;

import java.lang.reflect.Constructor;

import io.github.astrapi69.modjenesis.ObjenesisException;
import io.github.astrapi69.modjenesis.instantiator.ObjectInstantiator;
import io.github.astrapi69.modjenesis.instantiator.annotations.Instantiator;
import io.github.astrapi69.modjenesis.instantiator.annotations.Typology;

/**
 * Instantiates an object, WITHOUT calling it's constructor, using internal
 * sun.reflect.ReflectionFactory - a class only available on JDK's that use Sun's 1.4 (or later)
 * Java implementation. This is the best way to instantiate an object without any side effects
 * caused by the constructor - however it is not available on every platform.
 *
 * @author Joe Walnes
 * @see ObjectInstantiator
 */
@Instantiator(Typology.STANDARD)
public class SunReflectionFactoryInstantiator<T> implements ObjectInstantiator<T>
{

	private final Constructor<T> mungedConstructor;

	public SunReflectionFactoryInstantiator(Class<T> type)
	{
		Constructor<Object> javaLangObjectConstructor = getJavaLangObjectConstructor();
		mungedConstructor = SunReflectionFactoryHelper.newConstructorForSerialization(type,
			javaLangObjectConstructor);
		mungedConstructor.setAccessible(true);
	}

	public T newInstance(Object... initArgs)
	{
		try
		{
			return mungedConstructor.newInstance(initArgs);
		}
		catch (Exception e)
		{
			throw new ObjenesisException(e);
		}
	}

	private static Constructor<Object> getJavaLangObjectConstructor()
	{
		try
		{
			return Object.class.getConstructor((Class<?>[])null);
		}
		catch (NoSuchMethodException e)
		{
			throw new ObjenesisException(e);
		}
	}
}
