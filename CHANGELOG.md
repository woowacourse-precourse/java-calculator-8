##### Build System / Dependencies

*  upgrade Gradle versions ([d6b6fd85](https://github.com/best11gh/java-calculator-8/commit/d6b6fd852dbcde2e6303eafb9137674655d71cf3))

##### Documentation Changes

* **readme:**
  *  refine custom delimiter rules ([6e22e0c1](https://github.com/best11gh/java-calculator-8/commit/6e22e0c10bf2d822ff90d3c7e386efc84c1d1db8))
  *  add case for numeric custom delimiter exception ([19b4c62c](https://github.com/best11gh/java-calculator-8/commit/19b4c62ca63f2a22768250cae0209c62159af3b3))
  *  add feature specs and test cases ([9be883b2](https://github.com/best11gh/java-calculator-8/commit/9be883b226fd0d1a8b52517bd8c701b634119f78))

##### New Features

* **controller:**
  *  handle missing input with NoSuchElementException ([4a18f4ff](https://github.com/best11gh/java-calculator-8/commit/4a18f4ff0feb8fbb91e89f566c14e314a2adad90))
  *  connect input and output with StringCalculator ([de7fdc2c](https://github.com/best11gh/java-calculator-8/commit/de7fdc2c67b6d29d8467320127e820d4d4c7c6c8))
* **calculator:**  add validation for delimiter at string edges and include tests ([d685759d](https://github.com/best11gh/java-calculator-8/commit/d685759d91027d48b5d490224425d305a15bc620))
* **parser:**
  *  allow whitespace as custom delimiter ([96680b64](https://github.com/best11gh/java-calculator-8/commit/96680b642da63b6a61b0462a6216bafa181d6a38))
  *  extract body after custom delimiter with tests ([dcdba5d7](https://github.com/best11gh/java-calculator-8/commit/dcdba5d72a92ead222ecf7afc48499a224d05274))
* **view:**  add input and output view ([9cd36cf3](https://github.com/best11gh/java-calculator-8/commit/9cd36cf304585a78f970e697414458448282122f))
* **domain:**
  *  integrate parsing and calculation in StringCalculator ([a52feb50](https://github.com/best11gh/java-calculator-8/commit/a52feb508b100ac42e1702dc37c9ca47bc1ea748))
  *  add Numbers to validate positive tokens and sum values ([91cdc486](https://github.com/best11gh/java-calculator-8/commit/91cdc48671006ce4966b9addef64d7a32ff7b864))
* **util:**  add positive number check with tests ([e623b422](https://github.com/best11gh/java-calculator-8/commit/e623b422b4506978e94171ab9153268ef0c785eb))
* **delimiter:**
  *  support splitting body with multiple delimiters ([abd54ad7](https://github.com/best11gh/java-calculator-8/commit/abd54ad72befd1b98aafac54500064a827cb456e))
  *  extract custom delimiter and handle empty case ([bd4ac51d](https://github.com/best11gh/java-calculator-8/commit/bd4ac51d485df9d5261ea202518bd40836da382d))
  *  return empty when no custom syntax is present ([3f551943](https://github.com/best11gh/java-calculator-8/commit/3f5519436a9e01d9cd3fa1fb6f34ee51dbc4f431))
  *  reject numberic delimiter and add tests ([a5756c8b](https://github.com/best11gh/java-calculator-8/commit/a5756c8b3302f46306dcf8e5905300b733f51f63))
  *  validate custom delimiter length and add tests ([4fb1d0df](https://github.com/best11gh/java-calculator-8/commit/4fb1d0dfe7abe4780740e3831c80a822c8c73cae))
* **input:**  handle null input and add test case ([2b629dd5](https://github.com/best11gh/java-calculator-8/commit/2b629dd557be5482b51490a40549cd88f5a5d11e))
*  setup project ([d0a82b7d](https://github.com/best11gh/java-calculator-8/commit/d0a82b7d11bbabce3253514c307545ccb608c384))

##### Refactors

* **message:**  clarify error text for delimiter ([00083b86](https://github.com/best11gh/java-calculator-8/commit/00083b86389726a4cc18b85fd84487a6460b0dda))
* **view:**  simplify printResult with early return ([de9257d5](https://github.com/best11gh/java-calculator-8/commit/de9257d5b7d472f0fb26763bd55ac57dad779d78))
* **domain:**  trim number tokens ([16f4ae1e](https://github.com/best11gh/java-calculator-8/commit/16f4ae1ef7e975997486212f2526e87956b688da))
* **delimiter:**  move delimiter package into domain ([0b12d51a](https://github.com/best11gh/java-calculator-8/commit/0b12d51aa67018155b32bbd4afbde7cdf0240bf7))
* **structure:**  reorganize packages and rename extractor to parser ([91b5a351](https://github.com/best11gh/java-calculator-8/commit/91b5a351d2f49ec82fa2908bf62bb91102215062))

##### Code Style Changes

*  remove unused imports and debug print statements ([ffcbb10e](https://github.com/best11gh/java-calculator-8/commit/ffcbb10e63f004bb25da3aeb83409e5337bbd673))

##### Tests

*  refactor parameterized tests to MethodSource ([39a41630](https://github.com/best11gh/java-calculator-8/commit/39a41630bad3b8fd7c120ad133a75e6ec0e19790))
*  replace manual null and empty checks with @NullSource and @EmptySource ([8e948b8d](https://github.com/best11gh/java-calculator-8/commit/8e948b8da9f3ac5d0c3f88364ae852e98e83770d))
* **input:**  add test to verify non-null input ([3f71fd64](https://github.com/best11gh/java-calculator-8/commit/3f71fd64f615b0fafb584251f9a7b433eccb316a))

