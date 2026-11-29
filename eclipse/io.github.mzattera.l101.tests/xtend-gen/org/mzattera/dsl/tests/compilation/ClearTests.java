/**
 * Copyright 2025 Massimiliano "Maxi" Zattera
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
package org.mzattera.dsl.tests.compilation;

import com.google.inject.Inject;
import org.eclipse.xtend2.lib.StringConcatenation;
import org.eclipse.xtext.testing.InjectWith;
import org.eclipse.xtext.testing.extensions.InjectionExtension;
import org.eclipse.xtext.xbase.lib.Exceptions;
import org.eclipse.xtext.xbase.lib.Extension;
import org.eclipse.xtext.xbase.testing.CompilationTestHelper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mzattera.dsl.tests.L101InjectorProvider;

@ExtendWith(InjectionExtension.class)
@InjectWith(L101InjectorProvider.class)
@SuppressWarnings("all")
public class ClearTests {
  @Inject
  @Extension
  private CompilationTestHelper _compilationTestHelper;

  /**
   * Checks * is user to zero a register, rather than moving 0 into it.
   */
  @Test
  public void testCompilation1() {
    try {
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("SHORT y IN B, z IN B/;");
      _builder.newLine();
      _builder.append("LONG x IN C;");
      _builder.newLine();
      _builder.newLine();
      _builder.append("start ON V:");
      _builder.newLine();
      _builder.newLine();
      _builder.append("\t");
      _builder.append("1->x;");
      _builder.newLine();
      _builder.append("\t");
      _builder.append("PRINT x;");
      _builder.newLine();
      _builder.append("\t");
      _builder.append("1->y;");
      _builder.newLine();
      _builder.append("\t");
      _builder.append("PRINT y;");
      _builder.newLine();
      _builder.append("\t");
      _builder.append("1->z;");
      _builder.newLine();
      _builder.append("\t");
      _builder.append("PRINT z;");
      _builder.newLine();
      _builder.append("\t");
      _builder.newLine();
      _builder.append("\t");
      _builder.append("0->x;");
      _builder.newLine();
      _builder.append("\t");
      _builder.append("PRINT x;");
      _builder.newLine();
      _builder.append("\t");
      _builder.append("0->y;");
      _builder.newLine();
      _builder.append("\t");
      _builder.append("PRINT y;");
      _builder.newLine();
      _builder.append("\t");
      _builder.append("0->z;");
      _builder.newLine();
      _builder.append("\t");
      _builder.append("PRINT z;");
      _builder.newLine();
      StringConcatenation _builder_1 = new StringConcatenation();
      _builder_1.append("AV");
      _builder_1.newLine();
      _builder_1.append("A/↑");
      _builder_1.newLine();
      _builder_1.append("D/↓");
      _builder_1.newLine();
      _builder_1.append("C↑");
      _builder_1.newLine();
      _builder_1.append("C◇");
      _builder_1.newLine();
      _builder_1.append("A/↑");
      _builder_1.newLine();
      _builder_1.append("D/↓");
      _builder_1.newLine();
      _builder_1.append("B↑");
      _builder_1.newLine();
      _builder_1.append("B◇");
      _builder_1.newLine();
      _builder_1.append("A/↑");
      _builder_1.newLine();
      _builder_1.append("D/↓");
      _builder_1.newLine();
      _builder_1.append("B/↑");
      _builder_1.newLine();
      _builder_1.append("B/◇");
      _builder_1.newLine();
      _builder_1.append("C*");
      _builder_1.newLine();
      _builder_1.append("C◇");
      _builder_1.newLine();
      _builder_1.append("B*");
      _builder_1.newLine();
      _builder_1.append("B◇");
      _builder_1.newLine();
      _builder_1.append("B/*");
      _builder_1.newLine();
      _builder_1.append("B/◇");
      _builder_1.newLine();
      this._compilationTestHelper.assertCompilesTo(_builder, _builder_1);
    } catch (Throwable _e) {
      throw Exceptions.sneakyThrow(_e);
    }
  }
}
