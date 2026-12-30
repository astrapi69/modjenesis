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

import io.github.astrapi69.modjenesis.strategy.SerializingInstantiatorStrategy;

/**
 * Objenesis implementation using the {@link SerializingInstantiatorStrategy}.
 * 
 * @author Henri Tremblay
 */
public class ObjenesisSerializer extends ObjenesisBase
{

	/**
	 * Default constructor using the
	 * {@link io.github.astrapi69.modjenesis.strategy.SerializingInstantiatorStrategy}
	 */
	public ObjenesisSerializer()
	{
		super(new SerializingInstantiatorStrategy());
	}

	/**
	 * Instance using the
	 * {@link io.github.astrapi69.modjenesis.strategy.SerializingInstantiatorStrategy} with or
	 * without caching {@link io.github.astrapi69.modjenesis.instantiator.ObjectInstantiator}s
	 * 
	 * @param useCache
	 *            If {@link io.github.astrapi69.modjenesis.instantiator.ObjectInstantiator}s should
	 *            be cached
	 */
	public ObjenesisSerializer(boolean useCache)
	{
		super(new SerializingInstantiatorStrategy(), useCache);
	}
}
