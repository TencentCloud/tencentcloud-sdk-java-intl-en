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
package com.tencentcloudapi.vod.v20180717.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AigcImageTaskOutput extends AbstractModel {

    /**
    * <p>Information of the output file of an AIGC image generation task.</p>
    */
    @SerializedName("FileInfos")
    @Expose
    private AigcImageTaskOutputFileInfo [] FileInfos;

    /**
    * <p>Usage of AIGC image generation tasks.</p>
    */
    @SerializedName("Usage")
    @Expose
    private AigcImageTaskUsage Usage;

    /**
    * <p>Average usage of AIGC image generation tasks.</p>
    */
    @SerializedName("SvgUsage")
    @Expose
    private AigcImageTaskSvgUsage SvgUsage;

    /**
     * Get <p>Information of the output file of an AIGC image generation task.</p> 
     * @return FileInfos <p>Information of the output file of an AIGC image generation task.</p>
     */
    public AigcImageTaskOutputFileInfo [] getFileInfos() {
        return this.FileInfos;
    }

    /**
     * Set <p>Information of the output file of an AIGC image generation task.</p>
     * @param FileInfos <p>Information of the output file of an AIGC image generation task.</p>
     */
    public void setFileInfos(AigcImageTaskOutputFileInfo [] FileInfos) {
        this.FileInfos = FileInfos;
    }

    /**
     * Get <p>Usage of AIGC image generation tasks.</p> 
     * @return Usage <p>Usage of AIGC image generation tasks.</p>
     */
    public AigcImageTaskUsage getUsage() {
        return this.Usage;
    }

    /**
     * Set <p>Usage of AIGC image generation tasks.</p>
     * @param Usage <p>Usage of AIGC image generation tasks.</p>
     */
    public void setUsage(AigcImageTaskUsage Usage) {
        this.Usage = Usage;
    }

    /**
     * Get <p>Average usage of AIGC image generation tasks.</p> 
     * @return SvgUsage <p>Average usage of AIGC image generation tasks.</p>
     */
    public AigcImageTaskSvgUsage getSvgUsage() {
        return this.SvgUsage;
    }

    /**
     * Set <p>Average usage of AIGC image generation tasks.</p>
     * @param SvgUsage <p>Average usage of AIGC image generation tasks.</p>
     */
    public void setSvgUsage(AigcImageTaskSvgUsage SvgUsage) {
        this.SvgUsage = SvgUsage;
    }

    public AigcImageTaskOutput() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AigcImageTaskOutput(AigcImageTaskOutput source) {
        if (source.FileInfos != null) {
            this.FileInfos = new AigcImageTaskOutputFileInfo[source.FileInfos.length];
            for (int i = 0; i < source.FileInfos.length; i++) {
                this.FileInfos[i] = new AigcImageTaskOutputFileInfo(source.FileInfos[i]);
            }
        }
        if (source.Usage != null) {
            this.Usage = new AigcImageTaskUsage(source.Usage);
        }
        if (source.SvgUsage != null) {
            this.SvgUsage = new AigcImageTaskSvgUsage(source.SvgUsage);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "FileInfos.", this.FileInfos);
        this.setParamObj(map, prefix + "Usage.", this.Usage);
        this.setParamObj(map, prefix + "SvgUsage.", this.SvgUsage);

    }
}

