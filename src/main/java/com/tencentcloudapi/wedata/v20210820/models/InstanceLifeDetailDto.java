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
package com.tencentcloudapi.wedata.v20210820.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class InstanceLifeDetailDto extends AbstractModel {

    /**
    * **Instance status**
- [0] indicates waiting for an event
- [12] indicates waiting for upstream
- [6, 7, 9, 10, 18] indicates waiting to run
- [1, 19, 22] indicates running
- [21] indicates skipped
- [3] indicates failed retry
- [8, 4, 5, 13] indicates failed
- [2] indicates success
    */
    @SerializedName("State")
    @Expose
    private String State;

    /**
    * Time when the status started
    */
    @SerializedName("StartTime")
    @Expose
    private String StartTime;

    /**
    * **Instance lifecycle stage status**

- WAIT_UPSTREAM indicates waiting for event/upstream status
- WAIT_RUN indicates waiting for running status
- RUNNING indicates running status
- COMPLETE indicates final state - completed
- FAILED indicates final state - failed retry
- EXPIRED indicates final state - failed
- SKIP_RUNNING indicates final state - branch skipped by upstream branch node
- HISTORY indicates compatibility with historical instances before 2024-03-30. Instances after that date do not need to pay attention to this enum type.
    */
    @SerializedName("DetailState")
    @Expose
    private String DetailState;

    /**
    * Time when the status ended
    */
    @SerializedName("EndTime")
    @Expose
    private String EndTime;

    /**
     * Get **Instance status**
- [0] indicates waiting for an event
- [12] indicates waiting for upstream
- [6, 7, 9, 10, 18] indicates waiting to run
- [1, 19, 22] indicates running
- [21] indicates skipped
- [3] indicates failed retry
- [8, 4, 5, 13] indicates failed
- [2] indicates success 
     * @return State **Instance status**
- [0] indicates waiting for an event
- [12] indicates waiting for upstream
- [6, 7, 9, 10, 18] indicates waiting to run
- [1, 19, 22] indicates running
- [21] indicates skipped
- [3] indicates failed retry
- [8, 4, 5, 13] indicates failed
- [2] indicates success
     */
    public String getState() {
        return this.State;
    }

    /**
     * Set **Instance status**
- [0] indicates waiting for an event
- [12] indicates waiting for upstream
- [6, 7, 9, 10, 18] indicates waiting to run
- [1, 19, 22] indicates running
- [21] indicates skipped
- [3] indicates failed retry
- [8, 4, 5, 13] indicates failed
- [2] indicates success
     * @param State **Instance status**
- [0] indicates waiting for an event
- [12] indicates waiting for upstream
- [6, 7, 9, 10, 18] indicates waiting to run
- [1, 19, 22] indicates running
- [21] indicates skipped
- [3] indicates failed retry
- [8, 4, 5, 13] indicates failed
- [2] indicates success
     */
    public void setState(String State) {
        this.State = State;
    }

    /**
     * Get Time when the status started 
     * @return StartTime Time when the status started
     */
    public String getStartTime() {
        return this.StartTime;
    }

    /**
     * Set Time when the status started
     * @param StartTime Time when the status started
     */
    public void setStartTime(String StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get **Instance lifecycle stage status**

- WAIT_UPSTREAM indicates waiting for event/upstream status
- WAIT_RUN indicates waiting for running status
- RUNNING indicates running status
- COMPLETE indicates final state - completed
- FAILED indicates final state - failed retry
- EXPIRED indicates final state - failed
- SKIP_RUNNING indicates final state - branch skipped by upstream branch node
- HISTORY indicates compatibility with historical instances before 2024-03-30. Instances after that date do not need to pay attention to this enum type. 
     * @return DetailState **Instance lifecycle stage status**

- WAIT_UPSTREAM indicates waiting for event/upstream status
- WAIT_RUN indicates waiting for running status
- RUNNING indicates running status
- COMPLETE indicates final state - completed
- FAILED indicates final state - failed retry
- EXPIRED indicates final state - failed
- SKIP_RUNNING indicates final state - branch skipped by upstream branch node
- HISTORY indicates compatibility with historical instances before 2024-03-30. Instances after that date do not need to pay attention to this enum type.
     */
    public String getDetailState() {
        return this.DetailState;
    }

    /**
     * Set **Instance lifecycle stage status**

- WAIT_UPSTREAM indicates waiting for event/upstream status
- WAIT_RUN indicates waiting for running status
- RUNNING indicates running status
- COMPLETE indicates final state - completed
- FAILED indicates final state - failed retry
- EXPIRED indicates final state - failed
- SKIP_RUNNING indicates final state - branch skipped by upstream branch node
- HISTORY indicates compatibility with historical instances before 2024-03-30. Instances after that date do not need to pay attention to this enum type.
     * @param DetailState **Instance lifecycle stage status**

- WAIT_UPSTREAM indicates waiting for event/upstream status
- WAIT_RUN indicates waiting for running status
- RUNNING indicates running status
- COMPLETE indicates final state - completed
- FAILED indicates final state - failed retry
- EXPIRED indicates final state - failed
- SKIP_RUNNING indicates final state - branch skipped by upstream branch node
- HISTORY indicates compatibility with historical instances before 2024-03-30. Instances after that date do not need to pay attention to this enum type.
     */
    public void setDetailState(String DetailState) {
        this.DetailState = DetailState;
    }

    /**
     * Get Time when the status ended 
     * @return EndTime Time when the status ended
     */
    public String getEndTime() {
        return this.EndTime;
    }

    /**
     * Set Time when the status ended
     * @param EndTime Time when the status ended
     */
    public void setEndTime(String EndTime) {
        this.EndTime = EndTime;
    }

    public InstanceLifeDetailDto() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InstanceLifeDetailDto(InstanceLifeDetailDto source) {
        if (source.State != null) {
            this.State = new String(source.State);
        }
        if (source.StartTime != null) {
            this.StartTime = new String(source.StartTime);
        }
        if (source.DetailState != null) {
            this.DetailState = new String(source.DetailState);
        }
        if (source.EndTime != null) {
            this.EndTime = new String(source.EndTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "State", this.State);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "DetailState", this.DetailState);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);

    }
}

