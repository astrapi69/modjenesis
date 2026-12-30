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
package io.github.astrapi69.modjenesis.instantiator.util;

import java.lang.reflect.InvocationTargetException;

import io.github.astrapi69.modjenesis.ObjenesisException;

/**
 * Helper class for to play with classes.
 *
 * @author Henri Tremblay
 */
public final class ClassUtils
{

	private ClassUtils()
	{
	}

	/**
	 * Will convert a class name to its name in the class definition format (e.g
	 * {@code org.objenesis.EmptyClass} becomes {@code org/objenesis/EmptyClass})
	 *
	 * @param className
	 *            full class name including the package
	 * @return the internal name
	 */
	public static String classNameToInternalClassName(String className)
	{
		return className.replace('.', '/');
	}

	/**
	 * Will convert a class name to its class loader resource name (e.g
	 * {@code org.objenesis.EmptyClass} becomes {@code org/objenesis/EmptyClass.class})
	 *
	 * @param className
	 *            full class name including the package
	 * @return the resource name
	 */
	public static String classNameToResource(String className)
	{
		return classNameToInternalClassName(className) + ".class";
	}

	/**
	 * Check if this class already exists in the class loader and return it if it does
	 *
	 * @param <T>
	 *            type of the class returned
	 * @param classLoader
	 *            Class loader where to search the class
	 * @param className
	 *            Class name with full path
	 * @return the class if it already exists or null
	 */
	@SuppressWarnings("unchecked")
	public static <T> Class<T> getExistingClass(ClassLoader classLoader, String className)
	{
		try
		{
			return (Class<T>)Class.forName(className, true, classLoader);
		}
		catch (ClassNotFoundException e)
		{
			return null;
		}
	}

	public static <T> T newInstance(Class<T> clazz, Object... initArgs)
	{
		try
		{
			return clazz.getDeclaredConstructor(getParameterTypes(initArgs)).newInstance(initArgs);
		}
		catch (InstantiationException | IllegalAccessException | NoSuchMethodException
			| InvocationTargetException e)
		{
			throw new ObjenesisException(e);
		}
	}

	/**
	 * Get an {@link Class} object array of the given {@link Object} array
	 *
	 * @param parameterTypes
	 *            the parameter types
	 * @return the {@link Class} object array
	 */
	public static Class<?>[] getParameterTypes(Object... parameterTypes)
	{
		if (parameterTypes == null || parameterTypes.length == 0)
		{
			return new Class<?>[] { };
		}
		Class<?>[] parameterTypeClasses = new Class[parameterTypes.length];
		for (int i = 0; i < parameterTypes.length; i++)
		{
			parameterTypeClasses[i] = parameterTypes[i].getClass();
		}
		return parameterTypeClasses;
	}
}
