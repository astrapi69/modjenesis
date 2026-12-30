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

import io.github.astrapi69.modjenesis.ObjenesisException;
import io.github.astrapi69.modjenesis.instantiator.ObjectInstantiator;
import io.github.astrapi69.modjenesis.instantiator.annotations.Instantiator;
import io.github.astrapi69.modjenesis.instantiator.annotations.Typology;
import io.github.astrapi69.modjenesis.instantiator.util.UnsafeUtils;
import sun.misc.Unsafe;

/**
 * Instantiates an object, WITHOUT calling it's constructor, using
 * {@code sun.misc.Unsafe.allocateInstance()}. Unsafe and its methods are implemented by most modern
 * JVMs.
 *
 * @author Henri Tremblay
 * @see ObjectInstantiator
 */
@SuppressWarnings("restriction")
@Instantiator(Typology.STANDARD)
public class UnsafeFactoryInstantiator<T> implements ObjectInstantiator<T>
{

	private final Unsafe unsafe;
	private final Class<T> type;

	public UnsafeFactoryInstantiator(Class<T> type)
	{
		this.unsafe = UnsafeUtils.getUnsafe(); // retrieve it to fail right away at instantiator
												// creation if not there
		this.type = type;
	}

	public T newInstance(Object... initArgs)
	{
		try
		{
			return type.cast(unsafe.allocateInstance(type));
		}
		catch (InstantiationException e)
		{
			throw new ObjenesisException(e);
		}
	}
}
