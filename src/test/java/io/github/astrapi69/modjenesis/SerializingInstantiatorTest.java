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
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.NotSerializableException;
import java.io.Serializable;
import java.lang.reflect.InaccessibleObjectException;
import java.util.AbstractList;

import org.junit.jupiter.api.Test;

import io.github.astrapi69.modjenesis.ObjenesisException;
import io.github.astrapi69.modjenesis.ObjenesisSerializer;

/**
 * @author Henri Tremblay
 * @author Leonardo Mesquita
 */
public class SerializingInstantiatorTest
{

	@Test
	public void testNotSerializable()
	{
		ObjenesisSerializer o = new ObjenesisSerializer();
		ObjenesisException exception = assertThrows(ObjenesisException.class,
			() -> o.newInstance(Object.class));
		assertEquals(exception.getCause().getClass(), NotSerializableException.class);
	}

	@Test
	public void testConstructorOfTheJdkThatIsNotOpen()
	{
		ObjenesisSerializer o = new ObjenesisSerializer();
		ObjenesisException exception = assertThrows(ObjenesisException.class,
			() -> o.newInstance(NoElements.class));
		assertEquals("Unable to access constructor, try adding --add-opens yyy/zzz=modjenesis.main",
			exception.getMessage());
		assertInstanceOf(InaccessibleObjectException.class, exception.getCause());
	}

	/** Deserialization calls the constructor of the superclass, which is protected */
	private static class NoElements extends AbstractList<String> implements Serializable
	{
		private static final long serialVersionUID = 1L;

		@Override
		public String get(int index)
		{
			throw new IndexOutOfBoundsException(index);
		}

		@Override
		public int size()
		{
			return 0;
		}
	}

}
