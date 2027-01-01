## Change log
----------------------

Version 2.1-SNAPSHOT
-------------

Version 2.0
-------------

BREAKING:

- Java 25 is the minimum, up from 17
- the methods that make an object or an instantiator take no constructor arguments any more, as in Objenesis
  - compile your code again, even if it never passed an argument: what was compiled against 1.2 calls methods that are
    gone and ends in a `NoSuchMethodError`. Code without arguments needs no change for it
  - an own `Objenesis`, `ObjectInstantiator` or `InstantiatorStrategy` drops the parameter `Object...`
  - the usual ways to make an object call no constructor of the class, so the arguments were dropped or ended in an
    `ObjenesisException`. Only `ConstructorInstantiator`, `AccessibleInstantiator`, `NewInstanceInstantiator` and
    `ClassUtils.newInstance` used them. Whoever has arguments calls the constructor, for example
    `type.getDeclaredConstructor(String.class).newInstance("Ada")`
- `ClassUtils.newInstance`, and with it `NewInstanceInstantiator`, passes on what the constructor throws, a checked
  exception too, instead of wrapping it into an `ObjenesisException`
- `ProxyingInstantiator`, `MagicInstantiator` and their base class `DelegatingToExoticInstantiator` are gone. In
  Objenesis they forward to the library objenesis-exotic, which does not fit modjenesis; here the two called themselves
  until the stack was full, so they never made an object
- `ClassUtils.getParameterTypes` is gone
- the field `ObjenesisBase.cache` is private, as in Objenesis, so a subclass can no longer read or clear it

FIXED:

- the cache goes by the class instead of its name. Two classes of the same name from two class loaders shared an
  instantiator, so the second one got an object of the first
- `SingleInstantiatorStrategy` takes `ConstructorInstantiator` again; 1.1 and 1.2 refused it with an
  `ObjenesisException`
- `ObjenesisSerializer` answers with an `ObjenesisException` that points to `--add-opens` where the JDK does not let it
  in, for example for a serializable class that extends `AbstractList`. Its cause is the `InaccessibleObjectException`
  that came through before, which names the module and the package

CHANGED:

- modjenesis is under the Apache License, Version 2.0, as Objenesis is, whose modified copy it is. The jars and POMs of
  the releases before named only the MIT License. Every jar carries the license and a NOTICE about the origin and the
  changes under `META-INF`
- the classes are the ones of Objenesis 3.6, apart from the three named above. Before, they were in the state of October
  2023, between 3.3 and 3.4, with the constructor arguments added
- build only: Gradle 9.9.4, and every build plugin and test library at its newest release

Version 1.2
-------------

ADDED:

- new optional array of objects to be passed as arguments to the constructor call

CHANGED:

- removed unused dependency lombok

Version 1.1
-------------

ADDED:

- new optional array of objects to be passed as arguments to the constructor call in the interfaces Objenesis, InstantiatorStrategy and ObjectInstantiator

Version 1
-------------

ADDED:

- jdk version 17
- all classes from objenesis repository
- new module-info.java file for modularization

Notable links:
[keep a changelog](http://keepachangelog.com/en/1.0.0/) Don’t let your friends dump git logs into changelogs
