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

import io.github.astrapi69.modjenesis.instantiator.annotations.Instantiator;
import io.github.astrapi69.modjenesis.instantiator.annotations.Typology;
import io.github.astrapi69.modjenesis.instantiator.basic.DelegatingToExoticInstantiator;

/**
 * Shell keeping compatibility but delegating to objenesis-exotic which contains the real
 * implementation.
 *
 * @param <T>
 *            type of the class instantiated
 */
@Instantiator(Typology.STANDARD)
public class MagicInstantiator<T> extends DelegatingToExoticInstantiator<T>
{

	public MagicInstantiator(Class<T> type)
	{
		super("io.github.astrapi69.modjenesis.instantiator.sun.MagicInstantiator", type);
	}

}
