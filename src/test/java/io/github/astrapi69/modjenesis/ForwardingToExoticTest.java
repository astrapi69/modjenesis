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
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import io.github.astrapi69.modjenesis.instantiator.basic.ProxyingInstantiator;
import io.github.astrapi69.modjenesis.instantiator.sun.MagicInstantiator;

/**
 * In Objenesis these two forward to a class of the same name in the library objenesis-exotic. The
 * copy names itself in place of that class
 */
class ForwardingToExoticTest
{

	@Test
	@DisplayName("each of them calls its own constructor until the stack is full")
	void theyForwardToThemselves()
	{
		assertForwardsToItself(ProxyingInstantiator.class,
			() -> new ProxyingInstantiator<>(String.class));
		assertForwardsToItself(MagicInstantiator.class,
			() -> new MagicInstantiator<>(String.class));
	}

	private static void assertForwardsToItself(final Class<?> type, final Executable constructor)
	{
		RuntimeException thrown = assertThrows(RuntimeException.class, constructor);

		assertEquals("Failed to call constructor of " + type.getName(), thrown.getMessage());
	}
}
