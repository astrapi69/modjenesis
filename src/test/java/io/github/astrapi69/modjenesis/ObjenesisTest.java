/*
 * Copyright 2006-2026 the original author or authors.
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
package io.github.astrapi69.modjenesis;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import io.github.astrapi69.modjenesis.Objenesis;
import io.github.astrapi69.modjenesis.ObjenesisStd;
import io.github.astrapi69.modjenesis.instantiator.ObjectInstantiator;
import io.github.astrapi69.modjenesis.strategy.InstantiatorStrategy;

/**
 * @author Henri Tremblay
 */
public class ObjenesisTest
{

	@Test
	public final void testObjenesis()
	{
		Objenesis o = new ObjenesisStd();
		assertEquals(
			"io.github.astrapi69.modjenesis.ObjenesisStd using io.github.astrapi69.modjenesis.strategy.StdInstantiatorStrategy with caching",
			o.toString());
	}

	@Test
	public final void testObjenesis_WithoutCache()
	{
		Objenesis o = new ObjenesisStd(false);
		assertEquals(
			"io.github.astrapi69.modjenesis.ObjenesisStd using io.github.astrapi69.modjenesis.strategy.StdInstantiatorStrategy without caching",
			o.toString());

		ObjectInstantiator<? extends ObjenesisTest> instantiator = o.getInstantiatorOf(getClass());
		assertEquals(instantiator.newInstance().getClass(), getClass());
		ObjectInstantiator<? extends ObjenesisTest> otherInstantiator = o
			.getInstantiatorOf(getClass());
		assertNotSame(instantiator, otherInstantiator);
	}

	@Test
	public final void testNewInstance()
	{
		Objenesis o = new ObjenesisStd();
		assertEquals(getClass(), o.newInstance(getClass()).getClass());
	}

	@Test
	public final void testGetInstantiatorOf()
	{
		Objenesis o = new ObjenesisStd();
		ObjectInstantiator<?> i1 = o.getInstantiatorOf(getClass());
		// Test instance creation
		assertEquals(getClass(), i1.newInstance().getClass());

		// Test caching
		ObjectInstantiator<?> i2 = o.getInstantiatorOf(getClass());
		assertSame(i1, i2);
	}

	@Test
	public final void testGetInstantiatorOf_primitive()
	{
		Objenesis o = new ObjenesisStd();
		assertThrows(IllegalArgumentException.class, () -> o.getInstantiatorOf(long.class));
	}

	@Test
	public final void testToString()
	{
		Objenesis o = new ObjenesisStd()
		{
		};
		assertEquals(
			"io.github.astrapi69.modjenesis.ObjenesisTest$1 using io.github.astrapi69.modjenesis.strategy.StdInstantiatorStrategy with caching",
			o.toString());
	}
}

class MyStrategy implements InstantiatorStrategy
{
	public <T> ObjectInstantiator<T> newInstantiatorOf(Class<T> type)
	{
		return null;
	}
}
