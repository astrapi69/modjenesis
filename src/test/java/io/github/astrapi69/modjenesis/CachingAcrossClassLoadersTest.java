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

import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.net.URL;
import java.net.URLClassLoader;

import org.junit.jupiter.api.Test;

/**
 * One shared instance makes objects of two classes that have the same name and come from two class
 * loaders
 */
class CachingAcrossClassLoadersTest
{

	private static final String NAME = Context.class.getName();

	@Test
	void testCachingAcrossClassLoaders() throws Exception
	{
		Objenesis shared = new ObjenesisStd();
		URL[] testClasses = { getClass().getProtectionDomain().getCodeSource().getLocation() };
		ClassLoader withoutTheTests = getClass().getClassLoader().getParent();

		try (URLClassLoader loaderA = new URLClassLoader(testClasses, withoutTheTests);
			URLClassLoader loaderB = new URLClassLoader(testClasses, withoutTheTests))
		{
			Class<?> classA = Class.forName(NAME, true, loaderA);
			Class<?> classB = Class.forName(NAME, true, loaderB);
			assertNotSame(classA, classB);

			assertSame(classA, shared.newInstance(classA).getClass());
			// the cache goes by the name of the class, so the object is one of the first class
			assertSame(classA, shared.newInstance(classB).getClass());
		}
	}
}

class Context
{
}
