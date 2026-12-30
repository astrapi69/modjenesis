/*
 * Copyright 2026 Asterios Raptis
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
 */
package io.github.astrapi69.modjenesis;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import io.github.astrapi69.modjenesis.instantiator.ObjectInstantiator;
import io.github.astrapi69.modjenesis.instantiator.basic.ConstructorInstantiator;

/**
 * What becomes of the arguments for a constructor that every method takes since 1.1, although no
 * constructor is called
 */
class ConstructorArgumentsTest
{

	/** Has a constructor that takes the argument */
	public static class Named
	{

		private final String name;

		public Named(final String name)
		{
			this.name = name;
		}
	}

	@Test
	@DisplayName("newInstance of Objenesis drops them")
	void theyAreDropped()
	{
		assertNull(new ObjenesisStd().newInstance(Named.class, "Ada").name);
	}

	@Test
	@DisplayName("the instantiator that Objenesis picks fails with them, though a constructor would take them")
	void theyAreRefused()
	{
		ObjectInstantiator<Named> instantiator = new ObjenesisStd().getInstantiatorOf(Named.class,
			"Ada");

		ObjenesisException thrown = assertThrows(ObjenesisException.class,
			() -> instantiator.newInstance("Ada"));

		assertInstanceOf(IllegalArgumentException.class, thrown.getCause());
	}

	@Test
	@DisplayName("only the instantiator that calls a constructor uses them, and needs them again for every object")
	void theyAreUsed()
	{
		ObjectInstantiator<Named> instantiator = new ConstructorInstantiator<>(Named.class, "Ada");

		assertEquals("Bob", instantiator.newInstance("Bob").name);
		assertThrows(ObjenesisException.class, instantiator::newInstance);
	}
}
