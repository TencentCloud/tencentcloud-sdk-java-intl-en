/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RuleContentMemShellScan extends AbstractModel {

    /**
    * <p>Logical operator for memory trojan scan rule matching fields</p><p>Valid values:</p><ul><li>0: and, all filled regular expressions must be matched</li><li>1: or, any filled regular expression must be matched</li></ul>
    */
    @SerializedName("LogicalSymbol")
    @Expose
    private Long LogicalSymbol;

    /**
    * <p>Regular expression for class name matching</p>
    */
    @SerializedName("ClassNameRegexp")
    @Expose
    private String ClassNameRegexp;

    /**
    * <p>Regular expression for parent class name matching</p>
    */
    @SerializedName("SuperClassNameRegexp")
    @Expose
    private String SuperClassNameRegexp;

    /**
    * <p>Regular expression for inherited interface matching</p>
    */
    @SerializedName("InterfacesRegexp")
    @Expose
    private String InterfacesRegexp;

    /**
    * <p>Regular expression for annotation matching</p>
    */
    @SerializedName("AnnotationsRegexp")
    @Expose
    private String AnnotationsRegexp;

    /**
    * <p>Class loader to which it belongs</p>
    */
    @SerializedName("LoaderClassNameRegexp")
    @Expose
    private String LoaderClassNameRegexp;

    /**
     * Get <p>Logical operator for memory trojan scan rule matching fields</p><p>Valid values:</p><ul><li>0: and, all filled regular expressions must be matched</li><li>1: or, any filled regular expression must be matched</li></ul> 
     * @return LogicalSymbol <p>Logical operator for memory trojan scan rule matching fields</p><p>Valid values:</p><ul><li>0: and, all filled regular expressions must be matched</li><li>1: or, any filled regular expression must be matched</li></ul>
     */
    public Long getLogicalSymbol() {
        return this.LogicalSymbol;
    }

    /**
     * Set <p>Logical operator for memory trojan scan rule matching fields</p><p>Valid values:</p><ul><li>0: and, all filled regular expressions must be matched</li><li>1: or, any filled regular expression must be matched</li></ul>
     * @param LogicalSymbol <p>Logical operator for memory trojan scan rule matching fields</p><p>Valid values:</p><ul><li>0: and, all filled regular expressions must be matched</li><li>1: or, any filled regular expression must be matched</li></ul>
     */
    public void setLogicalSymbol(Long LogicalSymbol) {
        this.LogicalSymbol = LogicalSymbol;
    }

    /**
     * Get <p>Regular expression for class name matching</p> 
     * @return ClassNameRegexp <p>Regular expression for class name matching</p>
     */
    public String getClassNameRegexp() {
        return this.ClassNameRegexp;
    }

    /**
     * Set <p>Regular expression for class name matching</p>
     * @param ClassNameRegexp <p>Regular expression for class name matching</p>
     */
    public void setClassNameRegexp(String ClassNameRegexp) {
        this.ClassNameRegexp = ClassNameRegexp;
    }

    /**
     * Get <p>Regular expression for parent class name matching</p> 
     * @return SuperClassNameRegexp <p>Regular expression for parent class name matching</p>
     */
    public String getSuperClassNameRegexp() {
        return this.SuperClassNameRegexp;
    }

    /**
     * Set <p>Regular expression for parent class name matching</p>
     * @param SuperClassNameRegexp <p>Regular expression for parent class name matching</p>
     */
    public void setSuperClassNameRegexp(String SuperClassNameRegexp) {
        this.SuperClassNameRegexp = SuperClassNameRegexp;
    }

    /**
     * Get <p>Regular expression for inherited interface matching</p> 
     * @return InterfacesRegexp <p>Regular expression for inherited interface matching</p>
     */
    public String getInterfacesRegexp() {
        return this.InterfacesRegexp;
    }

    /**
     * Set <p>Regular expression for inherited interface matching</p>
     * @param InterfacesRegexp <p>Regular expression for inherited interface matching</p>
     */
    public void setInterfacesRegexp(String InterfacesRegexp) {
        this.InterfacesRegexp = InterfacesRegexp;
    }

    /**
     * Get <p>Regular expression for annotation matching</p> 
     * @return AnnotationsRegexp <p>Regular expression for annotation matching</p>
     */
    public String getAnnotationsRegexp() {
        return this.AnnotationsRegexp;
    }

    /**
     * Set <p>Regular expression for annotation matching</p>
     * @param AnnotationsRegexp <p>Regular expression for annotation matching</p>
     */
    public void setAnnotationsRegexp(String AnnotationsRegexp) {
        this.AnnotationsRegexp = AnnotationsRegexp;
    }

    /**
     * Get <p>Class loader to which it belongs</p> 
     * @return LoaderClassNameRegexp <p>Class loader to which it belongs</p>
     */
    public String getLoaderClassNameRegexp() {
        return this.LoaderClassNameRegexp;
    }

    /**
     * Set <p>Class loader to which it belongs</p>
     * @param LoaderClassNameRegexp <p>Class loader to which it belongs</p>
     */
    public void setLoaderClassNameRegexp(String LoaderClassNameRegexp) {
        this.LoaderClassNameRegexp = LoaderClassNameRegexp;
    }

    public RuleContentMemShellScan() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RuleContentMemShellScan(RuleContentMemShellScan source) {
        if (source.LogicalSymbol != null) {
            this.LogicalSymbol = new Long(source.LogicalSymbol);
        }
        if (source.ClassNameRegexp != null) {
            this.ClassNameRegexp = new String(source.ClassNameRegexp);
        }
        if (source.SuperClassNameRegexp != null) {
            this.SuperClassNameRegexp = new String(source.SuperClassNameRegexp);
        }
        if (source.InterfacesRegexp != null) {
            this.InterfacesRegexp = new String(source.InterfacesRegexp);
        }
        if (source.AnnotationsRegexp != null) {
            this.AnnotationsRegexp = new String(source.AnnotationsRegexp);
        }
        if (source.LoaderClassNameRegexp != null) {
            this.LoaderClassNameRegexp = new String(source.LoaderClassNameRegexp);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "LogicalSymbol", this.LogicalSymbol);
        this.setParamSimple(map, prefix + "ClassNameRegexp", this.ClassNameRegexp);
        this.setParamSimple(map, prefix + "SuperClassNameRegexp", this.SuperClassNameRegexp);
        this.setParamSimple(map, prefix + "InterfacesRegexp", this.InterfacesRegexp);
        this.setParamSimple(map, prefix + "AnnotationsRegexp", this.AnnotationsRegexp);
        this.setParamSimple(map, prefix + "LoaderClassNameRegexp", this.LoaderClassNameRegexp);

    }
}

