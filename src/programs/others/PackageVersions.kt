/*
 * Copyright 2026 Raghunandan Kavi
 *
 * Created by Raghunandan Kavi on 22 May 2026.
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

package programs.others

/**
 * Process "install <pkg> v<version>" and "latest <pkg>" queries.
 * install -> "true"; latest -> "v<newest version installed so far>" or "NotInstalled".
 */
fun main() {
    val queries = arrayOf(
        "install selenium v1.2.12",
        "install selenium v2",
        "latest selenium",
        "install selenium v2.1",
        "latest selenium",
        "latest meteor"
    )
    val out = solveVersion(queries)
    println(out.joinToString()) // true, true, v2, true, v2.1, NotInstalled
}



fun solveVersion(queries: Array<String>): MutableList<String> {
    val installed = mutableListOf<String>()
    var currMajor = -1
    var currMinor = -1
    var currPatch = -1
    var currVersion= ""

    queries.forEach{ query ->
        if(query.contains("install selenium")) {
        	val querySplitted =  query.trim().split(Regex("\\s+"))
        	val splitSize = querySplitted.size
        	if(splitSize > 1) {
            	val versionPart = querySplitted[2]
            	val splittedVersion = versionPart.trim().split(".")
            	val vSplittedSize = splittedVersion.size
            	var tmpMajor = -1
            	var tmpMinor = -1
            	var tmpPatch = -1
                when (vSplittedSize) {
                    3 -> {
                        tmpMajor = splittedVersion[0].replace("v","").toInt()
                        tmpMinor = splittedVersion[1].toInt()
                        tmpPatch = splittedVersion[2].toInt()
                    }
                    2 -> {
                        tmpMajor = splittedVersion[0].replace("v","").toInt()
                        tmpMinor = splittedVersion[1].toInt()
                    }
                    1 -> {
                        tmpMajor = splittedVersion[0].replace("v","").toInt()
                    }
                }
                // compare major, then minor, then patch; a missing part stays -1 so v2 < v2.1
                val isNewer = tmpMajor > currMajor ||
                    (tmpMajor == currMajor && tmpMinor > currMinor) ||
                    (tmpMajor == currMajor && tmpMinor == currMinor && tmpPatch > currPatch)
                if (isNewer) {
                    currMajor = tmpMajor
                    currMinor = tmpMinor
                    currPatch = tmpPatch
                }


                currVersion = "v${currMajor}"
                if(currMinor != -1) {
                    currVersion += ".$currMinor"
                }
                if(currPatch != -1) {
                    currVersion += ".$currPatch"
                }
                installed.add("true")
            }
        } else if(query.contains("latest selenium")) {
            installed.add(currVersion)
        } else {
            installed.add("NotInstalled")
        }
    }

    return installed
}

