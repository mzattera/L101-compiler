/*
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
package org.mzattera.dsl.tests.compilation

import com.google.inject.Inject
import org.eclipse.xtext.testing.InjectWith
import org.eclipse.xtext.testing.extensions.InjectionExtension
import org.eclipse.xtext.xbase.testing.CompilationTestHelper
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.^extension.ExtendWith
import org.mzattera.dsl.tests.L101InjectorProvider

@ExtendWith(InjectionExtension)
@InjectWith(L101InjectorProvider)
class ClearTests {

	@Inject extension CompilationTestHelper
		
/**
 * Checks * is user to zero a register, rather than moving 0 into it.
 */
	@Test
	def void testCompilation1() {
		'''
			SHORT y IN B, z IN B/;
			LONG x IN C;
			
			start ON V:
			
				1->x;
				PRINT x;
				1->y;
				PRINT y;
				1->z;
				PRINT z;
				
				0->x;
				PRINT x;
				0->y;
				PRINT y;
				0->z;
				PRINT z;
		'''.assertCompilesTo(
		'''
			AV
			A/↑
			D/↓
			C↑
			C◇
			A/↑
			D/↓
			B↑
			B◇
			A/↑
			D/↓
			B/↑
			B/◇
			C*
			C◇
			B*
			B◇
			B/*
			B/◇
		''')
	}
}
