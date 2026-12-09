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
package com.tencentcloudapi.dts.v20211206.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SkipDdlOnError extends AbstractModel {

    /**
    * 
    */
    @SerializedName("Tables")
    @Expose
    private String [] Tables;

    /**
    * 
    */
    @SerializedName("ErrorCodes")
    @Expose
    private Long [] ErrorCodes;

    /**
     * Get  
     * @return Tables 
     */
    public String [] getTables() {
        return this.Tables;
    }

    /**
     * Set 
     * @param Tables 
     */
    public void setTables(String [] Tables) {
        this.Tables = Tables;
    }

    /**
     * Get  
     * @return ErrorCodes 
     */
    public Long [] getErrorCodes() {
        return this.ErrorCodes;
    }

    /**
     * Set 
     * @param ErrorCodes 
     */
    public void setErrorCodes(Long [] ErrorCodes) {
        this.ErrorCodes = ErrorCodes;
    }

    public SkipDdlOnError() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SkipDdlOnError(SkipDdlOnError source) {
        if (source.Tables != null) {
            this.Tables = new String[source.Tables.length];
            for (int i = 0; i < source.Tables.length; i++) {
                this.Tables[i] = new String(source.Tables[i]);
            }
        }
        if (source.ErrorCodes != null) {
            this.ErrorCodes = new Long[source.ErrorCodes.length];
            for (int i = 0; i < source.ErrorCodes.length; i++) {
                this.ErrorCodes[i] = new Long(source.ErrorCodes[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "Tables.", this.Tables);
        this.setParamArraySimple(map, prefix + "ErrorCodes.", this.ErrorCodes);

    }
}

