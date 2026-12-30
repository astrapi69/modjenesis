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

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.jar.JarFile;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * modjenesis is a modified copy of Objenesis. The Apache License, Version 2.0, which Objenesis is
 * under, asks in section 4 for its text and the notice in every copy and for the original copyright
 * lines and a word about the change in every changed file
 */
class LicenseTest
{

	private static final String LICENSED_UNDER_APACHE = "Licensed under the Apache License, Version 2.0";

	@Test
	@DisplayName("every source file is under the Apache License and names whose it is")
	void everySourceFile_namesItsCopyrightAndTheApacheLicense() throws IOException
	{
		List<Path> sources = sources();
		List<Path> without = sources.stream().filter(source -> !isLicensed(headerOf(source)))
			.toList();

		assertTrue(sources.size() > 40, "only " + sources.size() + " source files were read");
		assertEquals(List.of(), without);
	}

	@Test
	@DisplayName("every class of the library keeps the header of Objenesis, of which it is a copy")
	void everyClass_keepsTheHeaderOfObjenesis() throws IOException
	{
		List<Path> classes = sources().stream().filter(source -> source.startsWith("src/main"))
			.filter(source -> !source.endsWith("module-info.java")).toList();

		assertTrue(classes.size() > 30, "only " + classes.size() + " classes were read");
		assertEquals(List.of(),
			classes.stream().filter(source -> !isOfObjenesis(headerOf(source))).toList());
	}

	@Test
	@DisplayName("the jar carries the license and the notice of Objenesis")
	void jar_carriesTheLicenseAndTheNotice() throws IOException
	{
		try (JarFile jar = new JarFile(System.getProperty("modjenesis.jar")))
		{
			byte[] notice = contentOf(jar, "META-INF/NOTICE");

			assertArrayEquals(Files.readAllBytes(Path.of("LICENSE")),
				contentOf(jar, "META-INF/LICENSE"));
			assertArrayEquals(Files.readAllBytes(Path.of("NOTICE")), notice);
			assertTrue(new String(notice, StandardCharsets.UTF_8)
				.contains("Copyright 2006-2026 Joe Walnes, Henri Tremblay, Leonardo Mesquita"));
		}
	}

	private static List<Path> sources() throws IOException
	{
		try (Stream<Path> files = Files.walk(Path.of("src")))
		{
			return files.filter(file -> file.toString().endsWith(".java")).sorted().toList();
		}
	}

	private static String headerOf(final Path source)
	{
		try
		{
			String text = Files.readString(source);
			return text.substring(0, Math.max(0, text.indexOf("*/")));
		}
		catch (IOException unreadable)
		{
			throw new UncheckedIOException(unreadable);
		}
	}

	private static boolean isLicensed(final String header)
	{
		return header.contains(LICENSED_UNDER_APACHE)
			&& (isOfObjenesis(header) || header.contains("Asterios Raptis"));
	}

	private static boolean isOfObjenesis(final String header)
	{
		return header.contains("the original author or authors.")
			&& header.contains("modified copy of the one in Objenesis");
	}

	private static byte[] contentOf(final JarFile jar, final String name) throws IOException
	{
		ZipEntry entry = jar.getEntry(name);
		assertNotNull(entry, name + " is not in " + jar.getName());
		try (InputStream content = jar.getInputStream(entry))
		{
			return content.readAllBytes();
		}
	}
}
