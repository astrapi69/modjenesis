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
package io.github.astrapi69.modjenesis.strategy;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import io.github.astrapi69.modjenesis.ObjenesisBase;
import io.github.astrapi69.modjenesis.ObjenesisException;
import io.github.astrapi69.modjenesis.instantiator.ObjectInstantiator;
import io.github.astrapi69.modjenesis.instantiator.basic.ConstructorInstantiator;
import io.github.astrapi69.modjenesis.instantiator.basic.NewInstanceInstantiator;
import io.github.astrapi69.modjenesis.instantiator.sun.SunReflectionFactoryInstantiator;
import io.github.astrapi69.modjenesis.instantiator.sun.UnsafeFactoryInstantiator;

/**
 * A strategy that always takes the same instantiator
 */
class SingleInstantiatorStrategyTest
{

	/** Every instantiator can make an object of this class */
	public static class Simple
	{
	}

	@ParameterizedTest
	@ValueSource(classes = { NewInstanceInstantiator.class, SunReflectionFactoryInstantiator.class,
			UnsafeFactoryInstantiator.class })
	@DisplayName("an object is made with the instantiator it was given")
	void anObjectIsMade(final Class<? extends ObjectInstantiator<?>> instantiator)
	{
		ObjenesisBase objenesis = new ObjenesisBase(new SingleInstantiatorStrategy(instantiator));

		assertInstanceOf(instantiator, objenesis.getInstantiatorOf(Simple.class));
		assertInstanceOf(Simple.class, objenesis.newInstance(Simple.class));
	}

	@Test
	@DisplayName("the instantiator that calls a constructor is refused, since its own takes the arguments too")
	void theConstructorInstantiatorIsRefused()
	{
		ObjenesisException thrown = assertThrows(ObjenesisException.class,
			() -> new SingleInstantiatorStrategy(ConstructorInstantiator.class));

		assertInstanceOf(NoSuchMethodException.class, thrown.getCause());
	}
}
