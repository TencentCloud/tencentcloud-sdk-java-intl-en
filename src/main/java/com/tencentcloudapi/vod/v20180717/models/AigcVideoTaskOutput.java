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

public class AigcVideoTaskOutput extends AbstractModel {

    /**
    * <p>Output file information of the AIGC video generation task.</p>
    */
    @SerializedName("FileInfos")
    @Expose
    private AigcVideoTaskOutputFileInfo [] FileInfos;

    /**
    * <p>Task ID of the task whose type is Procedure. This task is initiated if a task flow template (Procedure) is specified when initiating <a href="https://www.tencentcloud.com/document/product/266/126239?from_cn_redirect=1">Create AIGC Video Generation Task</a>, and the task flow template specifies one or more of MediaProcessTask, AiAnalysisTask, and AiRecognitionTask.</p>
    */
    @SerializedName("ProcedureTaskIds")
    @Expose
    private String [] ProcedureTaskIds;

    /**
    * <p>Duration of the input video, in seconds.</p>
    */
    @SerializedName("TotalInputVideoDuration")
    @Expose
    private Long TotalInputVideoDuration;

    /**
    * <p>Usage information of the AIGC video generation task.</p>
    */
    @SerializedName("Usage")
    @Expose
    private AigcVideoTaskUsage Usage;

    /**
     * Get <p>Output file information of the AIGC video generation task.</p> 
     * @return FileInfos <p>Output file information of the AIGC video generation task.</p>
     */
    public AigcVideoTaskOutputFileInfo [] getFileInfos() {
        return this.FileInfos;
    }

    /**
     * Set <p>Output file information of the AIGC video generation task.</p>
     * @param FileInfos <p>Output file information of the AIGC video generation task.</p>
     */
    public void setFileInfos(AigcVideoTaskOutputFileInfo [] FileInfos) {
        this.FileInfos = FileInfos;
    }

    /**
     * Get <p>Task ID of the task whose type is Procedure. This task is initiated if a task flow template (Procedure) is specified when initiating <a href="https://www.tencentcloud.com/document/product/266/126239?from_cn_redirect=1">Create AIGC Video Generation Task</a>, and the task flow template specifies one or more of MediaProcessTask, AiAnalysisTask, and AiRecognitionTask.</p> 
     * @return ProcedureTaskIds <p>Task ID of the task whose type is Procedure. This task is initiated if a task flow template (Procedure) is specified when initiating <a href="https://www.tencentcloud.com/document/product/266/126239?from_cn_redirect=1">Create AIGC Video Generation Task</a>, and the task flow template specifies one or more of MediaProcessTask, AiAnalysisTask, and AiRecognitionTask.</p>
     */
    public String [] getProcedureTaskIds() {
        return this.ProcedureTaskIds;
    }

    /**
     * Set <p>Task ID of the task whose type is Procedure. This task is initiated if a task flow template (Procedure) is specified when initiating <a href="https://www.tencentcloud.com/document/product/266/126239?from_cn_redirect=1">Create AIGC Video Generation Task</a>, and the task flow template specifies one or more of MediaProcessTask, AiAnalysisTask, and AiRecognitionTask.</p>
     * @param ProcedureTaskIds <p>Task ID of the task whose type is Procedure. This task is initiated if a task flow template (Procedure) is specified when initiating <a href="https://www.tencentcloud.com/document/product/266/126239?from_cn_redirect=1">Create AIGC Video Generation Task</a>, and the task flow template specifies one or more of MediaProcessTask, AiAnalysisTask, and AiRecognitionTask.</p>
     */
    public void setProcedureTaskIds(String [] ProcedureTaskIds) {
        this.ProcedureTaskIds = ProcedureTaskIds;
    }

    /**
     * Get <p>Duration of the input video, in seconds.</p> 
     * @return TotalInputVideoDuration <p>Duration of the input video, in seconds.</p>
     */
    public Long getTotalInputVideoDuration() {
        return this.TotalInputVideoDuration;
    }

    /**
     * Set <p>Duration of the input video, in seconds.</p>
     * @param TotalInputVideoDuration <p>Duration of the input video, in seconds.</p>
     */
    public void setTotalInputVideoDuration(Long TotalInputVideoDuration) {
        this.TotalInputVideoDuration = TotalInputVideoDuration;
    }

    /**
     * Get <p>Usage information of the AIGC video generation task.</p> 
     * @return Usage <p>Usage information of the AIGC video generation task.</p>
     */
    public AigcVideoTaskUsage getUsage() {
        return this.Usage;
    }

    /**
     * Set <p>Usage information of the AIGC video generation task.</p>
     * @param Usage <p>Usage information of the AIGC video generation task.</p>
     */
    public void setUsage(AigcVideoTaskUsage Usage) {
        this.Usage = Usage;
    }

    public AigcVideoTaskOutput() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AigcVideoTaskOutput(AigcVideoTaskOutput source) {
        if (source.FileInfos != null) {
            this.FileInfos = new AigcVideoTaskOutputFileInfo[source.FileInfos.length];
            for (int i = 0; i < source.FileInfos.length; i++) {
                this.FileInfos[i] = new AigcVideoTaskOutputFileInfo(source.FileInfos[i]);
            }
        }
        if (source.ProcedureTaskIds != null) {
            this.ProcedureTaskIds = new String[source.ProcedureTaskIds.length];
            for (int i = 0; i < source.ProcedureTaskIds.length; i++) {
                this.ProcedureTaskIds[i] = new String(source.ProcedureTaskIds[i]);
            }
        }
        if (source.TotalInputVideoDuration != null) {
            this.TotalInputVideoDuration = new Long(source.TotalInputVideoDuration);
        }
        if (source.Usage != null) {
            this.Usage = new AigcVideoTaskUsage(source.Usage);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "FileInfos.", this.FileInfos);
        this.setParamArraySimple(map, prefix + "ProcedureTaskIds.", this.ProcedureTaskIds);
        this.setParamSimple(map, prefix + "TotalInputVideoDuration", this.TotalInputVideoDuration);
        this.setParamObj(map, prefix + "Usage.", this.Usage);

    }
}

