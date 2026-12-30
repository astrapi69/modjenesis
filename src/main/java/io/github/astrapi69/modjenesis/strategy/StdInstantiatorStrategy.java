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
package io.github.astrapi69.modjenesis.strategy;

import static io.github.astrapi69.modjenesis.strategy.PlatformDescription.*;

import java.io.Serializable;

import io.github.astrapi69.modjenesis.instantiator.ObjectInstantiator;
import io.github.astrapi69.modjenesis.instantiator.android.Android10Instantiator;
import io.github.astrapi69.modjenesis.instantiator.android.Android17Instantiator;
import io.github.astrapi69.modjenesis.instantiator.android.Android18Instantiator;
import io.github.astrapi69.modjenesis.instantiator.basic.AccessibleInstantiator;
import io.github.astrapi69.modjenesis.instantiator.basic.ObjectInputStreamInstantiator;
import io.github.astrapi69.modjenesis.instantiator.gcj.GCJInstantiator;
import io.github.astrapi69.modjenesis.instantiator.perc.PercInstantiator;
import io.github.astrapi69.modjenesis.instantiator.sun.SunReflectionFactoryInstantiator;
import io.github.astrapi69.modjenesis.instantiator.sun.UnsafeFactoryInstantiator;

/**
 * Guess the best instantiator for a given class. The instantiator will instantiate the class
 * without calling any constructor. Currently, the selection doesn't depend on the class. It relies
 * on the
 * <ul>
 * <li>JVM version</li>
 * <li>JVM vendor</li>
 * <li>JVM vendor version</li>
 * </ul>
 * However, instantiators are stateful and so dedicated to their class.
 *
 * @author Henri Tremblay
 * @see ObjectInstantiator
 */
public class StdInstantiatorStrategy extends BaseInstantiatorStrategy
{

	/**
	 * Return an {@link ObjectInstantiator} allowing to create instance without any constructor
	 * being called.
	 *
	 * @param type
	 *            Class to instantiate
	 * @return The ObjectInstantiator for the class
	 */
	@Override
	public <T> ObjectInstantiator<T> newInstantiatorOf(Class<T> type)
	{

		if (PlatformDescription.isThisJVM(HOTSPOT) || PlatformDescription.isThisJVM(OPENJDK))
		{
			// The UnsafeFactoryInstantiator would also work. But according to benchmarks, it is 2.5
			// times slower. So I prefer to use this one
			return new SunReflectionFactoryInstantiator<>(type);
		}
		else if (PlatformDescription.isThisJVM(DALVIK))
		{
			if (PlatformDescription.isAndroidOpenJDK())
			{
				// Starting at Android N which is based on OpenJDK
				return new UnsafeFactoryInstantiator<>(type);
			}
			if (ANDROID_VERSION <= 10)
			{
				// Android 2.3 Gingerbread and lower
				return new Android10Instantiator<>(type);
			}
			if (ANDROID_VERSION <= 17)
			{
				// Android 3.0 Honeycomb to 4.2 Jelly Bean
				return new Android17Instantiator<>(type);
			}
			// Android 4.3 until Android N
			return new Android18Instantiator<>(type);
		}
		else if (PlatformDescription.isThisJVM(GNU))
		{
			return new GCJInstantiator<>(type);
		}
		else if (PlatformDescription.isThisJVM(PERC))
		{
			return new PercInstantiator<>(type);
		}

		// Fallback instantiator, should work with most modern JVM
		return new UnsafeFactoryInstantiator<>(type);

	}
}
