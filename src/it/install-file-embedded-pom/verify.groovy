/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

File installed = new File(basedir, "target/file-repo/org/apache/maven/plugins/install/its/minstall52/1.0-SNAPSHOT")
assert new File(installed, "minstall52-1.0-SNAPSHOT.jar").isFile()
assert new File(installed, "minstall52-1.0-SNAPSHOT.pom").isFile()
assert !new File(basedir, "target/skipped-repo").exists()

File buildLog = new File(basedir, 'build.log')
assert buildLog.exists()
assert buildLog.text.contains("[INFO] Loading META-INF/maven/org.apache.maven.plugins.install.its/minstall52/pom.xml from")
assert buildLog.text.contains("[INFO] Using JAR embedded POM as pomFile")
assert buildLog.text.contains("[INFO] Skipping artifact installation")
