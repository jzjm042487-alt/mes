<template>
    <div>
        <el-dialog title="筒身排料导入" :visible.sync="Simplifiedbody" width="85%" center :close-on-click-modal="false"
            :show-close="false" top="4vh">
            <div class="searchFrom_header" style="margin: 0;padding-top: 0;">
                <div class="flex" style="font-size: 14px;">

                </div>
                <div>
                    <div class="flex" style="align-items: center; justify-content: space-between;">
                        <el-button size="small" >查看排料</el-button>
                        <div style="margin: 0 10px">
                            <el-upload action :limit="1" :show-file-list="false" :http-request="getExcelyuancail"
                                :file-list="fileListyuancail">
                                <el-button size="small" >点击上传</el-button>
                            </el-upload>
                        </div>

                    </div>
                </div>
            </div>
            <VTable :isBorder="true" :loading="loading" :columns="Benddata_columns" height="60vh"
                :table-data="Benddata_data">
                <!-- <template  slot="mombendnumber" slot-scope="{ row }">
              <el-input style="width: 100%;"  oninput ="value=value.replace(/[^\d]/g,'')"  v-model="row.mombendnumber" clearable  placeholder="弯数" size="mini"></el-input>
            </template> -->

            </VTable>
            <span slot="footer" class="dialog-footer">
                <el-button :disabled="loading" @click="Benddata_close">取 消</el-button>
                <el-button :disabled="loading" type="primary" @click="Benddata_submit">确 定</el-button>
            </span>
        </el-dialog>
        <el-dialog title="筒身排料编制" :visible.sync="Simplifiedbodyworkout" width="95%" center :close-on-click-modal="false"
            :show-close="false" top="4vh" v-loading="loading" element-loading-text="加载中...">
            <div id="pdfDom" style="width: 100%;">
                <div style="width: 100%;justify-content: space-between;" class="flex">
                    <div class="workout_left_view">
                        <!-- 左侧头部 -->
                        <div class="workout_left_header">
                            <div class="flex workout_left_headerview1">
                                <div> <span>工号：</span> {{ selectlistform.momjobnumber }}</div>
                            </div>
                            <div class="flex workout_left_headerview1">
                                <div> <span>部件号：</span> {{ selectlistform.mompartdrawingnumber }}</div>
                            </div>
                            <div class="flex workout_left_headerview1">
                                <div> <span>零件图号/名称：</span> {{ selectlistform.drawing }}/{{ selectlistform.compname2 }}
                                </div>
                            </div>
                            <div class="flex workout_left_headerview1">
                                <div> <span>规格：</span> {{ selectlistform.plmguige }}</div>
                            </div>
                            <div class="flex workout_left_headerview1">
                                <div> <span>材质：</span> {{ selectlistform.material }}</div>
                            </div>
                            <div class="flex workout_left_headerview1">
                                <div> <span>数量：</span> {{ selectlistform.qty }}</div>
                            </div>
                        </div>
                        <!-- 示意图 -->
                        <div style="padding: 20px 0;font-weight: 600">示意图</div>  
                        <div style="padding-right: 10px;padding-top: 30px;">
                            <div class="Schematic_diagram_view">
                                <div style="width: 100%;">
                                    <div class="Schematic_diagram">
                                        <div class="weldseamtypeListright" style="right: -40px;display: flex;justify-content: flex-end;"
                                                    v-if="circumferential_number == 3">
                                                    <el-select style="width: 100px;" clearable
                                                        :disabled="selectlistform.layoutstatus == 1"
                                                        v-model="weldseamtypeList[weldseamtypeList.length - 1]"
                                                        size="mini" placeholder="焊缝类型">
                                                        <el-option label="工艺焊缝" value="工艺焊缝"></el-option>
                                                        <el-option label="设计焊缝" value="设计焊缝"></el-option>
                                                    </el-select>
                                                </div>
                                        <div class="Schematic_center_view" v-for="(item, index) in Schematicdata"
                                            :key="index"
                                            :style="{ width: circumferential_width + '%', 'border-right': (index < Schematicdata.length - 1 && Schematicdata.length > 1 ? '' : '#999') }">
                                            <div>
                                                <!-- 右 -->
                                                <div class="weldseamtypeListright"
                                                    style="right: -40px;display: flex;justify-content: flex-end;"
                                                    v-if="circumferential_number == 2">
                                                    <el-select style="width: 100px;" clearable
                                                        :disabled="selectlistform.layoutstatus == 1"
                                                        v-model="weldseamtypeList[index]" size="mini"
                                                        placeholder="焊缝类型">
                                                        <el-option label="工艺焊缝" value="工艺焊缝"></el-option>
                                                        <el-option label="设计焊缝" value="设计焊缝"></el-option>
                                                    </el-select>
                                                </div>
                                                <div class="topelement" v-if="circumferential_number == 2"></div>
                                                <div class="topelement_num" v-if="circumferential_number == 2">H{{ index
                                                    + 1
                                                    }} <span>{{ seamremarksList[index] }}</span>
                                                </div>
                                                <!-- 左 -->
                                                <div class="weldseamtypeList" v-if="circumferential_number == 1">
                                                    <el-select style="width: 100px;" clearable
                                                        :disabled="selectlistform.layoutstatus == 1"
                                                        v-model="weldseamtypeList[index]" size="mini"
                                                        placeholder="焊缝类型">
                                                        <el-option label="工艺焊缝" value="工艺焊缝"></el-option>
                                                        <el-option label="设计焊缝" value="设计焊缝"></el-option>
                                                    </el-select>
                                                </div>
                                                <div class="topelement2" v-if="circumferential_number == 1"></div>
                                                <div class="topelement_num2" v-if="circumferential_number == 1">H{{ index
                                                    + 1
                                                    }} <span>{{ seamremarksList[index] }}</span>
                                                </div>
                                                <!-- 两端 -->
                                                <div class="weldseamtypeList" v-if="circumferential_number == 3">
                                                    <el-select style="width: 100px;" clearable
                                                        :disabled="selectlistform.layoutstatus == 1"
                                                        v-model="weldseamtypeList[index]" size="mini"
                                                        placeholder="焊缝类型">
                                                        <el-option label="工艺焊缝" value="工艺焊缝"></el-option>
                                                        <el-option label="设计焊缝" value="设计焊缝"></el-option>
                                                    </el-select>
                                                </div>
                                               
                                                <div class="topelement2" v-if="circumferential_number == 3"></div>
                                                <div class="topelement_num2" v-if="circumferential_number == 3">H{{ index
                                                    + 1
                                                    }}
                                                    <span>{{ seamremarksList[index] }}</span>
                                                </div>
                                                <div class="topelement"
                                                    v-if="circumferential_number == 3 && Schematicdata.length - 1 == index">
                                                </div>
                                                <div class="topelement_num"
                                                    v-if="circumferential_number == 3 && Schematicdata.length - 1 == index">
                                                    H{{ Schematicdata.length + 1 }} <span
                                                        v-if="index == Schematicdata.length - 1">{{ seamremarksList[seamremarksList.length - 1] }}</span>
                                                </div>
                                                <!-- 无底部焊缝 -->
                                                <div class="topelement"
                                                    v-if="circumferential_number == 4 && Schematicdata.length - 1 != index">
                                                </div>
                                                <div class="weldseamtypeListright" style="right: -60px;display: flex;justify-content: flex-end;"
                                                    v-if="circumferential_number == 4 && Schematicdata.length - 1 != index">
                                                    <el-select style="width: 100px;" clearable
                                                        :disabled="selectlistform.layoutstatus == 1"
                                                        v-model="weldseamtypeList[index]" size="mini"
                                                        placeholder="焊缝类型">
                                                        <el-option label="工艺焊缝" value="工艺焊缝"></el-option>
                                                        <el-option label="设计焊缝" value="设计焊缝"></el-option>
                                                    </el-select>
                                                </div>
                                                <div class="topelement_num"
                                                    v-if="circumferential_number == 4 && Schematicdata.length - 1 != index">
                                                    H{{ index + 1 }} <span>{{ seamremarksList[index] }}</span>
                                                </div>
                                            </div>
                                            <div>
                                                <div style="margin: auto;margin-top: 7px;">
                                                    <el-select style="width: 80px;"
                                                        :disabled="selectlistform.layoutstatus == 1" clearable
                                                        v-model="shelltypeList[index]" size="mini" placeholder="筒节类别">
                                                        <el-option label="筒节" value="筒节"></el-option>
                                                        <el-option label="三通" value="三通"></el-option>
                                                        <el-option label="弯头" value="弯头"></el-option>
                                                        <el-option label="过渡管" value="过渡管"></el-option>
                                                    </el-select>
                                                </div>
                                                <div v-if="index != Schematicdata.length - 1" class="element"></div>
                                            </div>
                                            <div>
                                                <div v-if="Schematicdata.length == 1" style="bottom:46%"
                                                    class="element">
                                                </div>
                                            </div>
                                            <div style="padding-top: 10px;position: relative;">
                                                {{ item.name }}
                                            </div>
                                        </div>
                                        <!-- 底部左右线箭头 -->
                                        <div class="Schematic_diagrambottom">
                                            <i class="el-icon-back"></i>
                                            <div></div>
                                            <i class="el-icon-right"></i>
                                        </div>
                                    </div>
                                    <div style="text-align: center;">L</div>
                                </div>
                            </div>
                        </div>
                        <!--  -->
                        <div ref="divToCapture"
                            style="padding-right: 10px;width: 520px;position: absolute;top: 0;left: 0; z-index: -1;">
                            <div class="Schematic_diagram_view" style="height: 150px;">
                                <div style="width: 500px;">
                                    <div class="Schematic_diagram" style="height: 91px;">
                                        <div class="Schematic_center_view" style="height: 91px;"
                                            v-for="(item, index) in Schematicdata" :key="index"
                                            :style="{ width: circumferential_width + '%', 'border-right': (index < Schematicdata.length - 1 && Schematicdata.length > 1 ? '' : '#999') }">
                                            <div style="background-color: #fff;border-bottom: 1px solid #fff;">
                                                <!-- 右 -->
                                                <div class="topelement" v-if="circumferential_number == 2"></div>
                                                <div class="topelement_num" v-if="circumferential_number == 2">H{{ index
                                                    + 1
                                                    }} <span v-if="index == 0">{{ seamremarksList[0] }}</span>
                                                    <span v-if="index == 1">{{ seamremarksList[1] }}</span>
                                                    <span v-if="index == 2">{{ seamremarksList[2] }}</span>
                                                    <span v-if="index == 3">{{ seamremarksList[3] }}</span>
                                                    <span v-if="index == 4">{{ seamremarksList[4] }}</span>
                                                    <span v-if="index == 5">{{ seamremarksList[5] }}</span>
                                                </div>
                                                <!-- 左 -->
                                                <div class="topelement2" v-if="circumferential_number == 1"></div>
                                                <div class="topelement_num2" v-if="circumferential_number == 1">H{{ index
                                                    + 1
                                                    }} <span v-if="index == 0">{{ seamremarksList[0] }}</span>
                                                    <span v-if="index == 1">{{ seamremarksList[1] }}</span>
                                                    <span v-if="index == 2">{{ seamremarksList[2] }}</span>
                                                    <span v-if="index == 3">{{ seamremarksList[3] }}</span>
                                                    <span v-if="index == 4">{{ seamremarksList[4] }}</span>
                                                    <span v-if="index == 5">{{ seamremarksList[5] }}</span>
                                                </div>
                                                <!-- 两端 -->
                                                <div class="topelement2" v-if="circumferential_number == 3"></div>
                                                <div class="topelement_num2" v-if="circumferential_number == 3">H{{ index
                                                    + 1
                                                    }}
                                                    <span v-if="index == 0">{{ seamremarksList[0] }}</span>
                                                    <span v-if="index == 1">{{ seamremarksList[1] }}</span>
                                                    <span v-if="index == 2">{{ seamremarksList[2] }}</span>
                                                    <span v-if="index == 3">{{ seamremarksList[3] }}</span>
                                                    <span v-if="index == 4">{{ seamremarksList[4] }}</span>
                                                    <span v-if="index == 5">{{ seamremarksList[5] }}</span>
                                                </div>
                                                <div class="topelement"
                                                    v-if="circumferential_number == 3 && Schematicdata.length - 1 == index">
                                                </div>
                                                <div class="topelement_num"
                                                    v-if="circumferential_number == 3 && Schematicdata.length - 1 == index">
                                                    H{{ Schematicdata.length + 1 }} <span
                                                        v-if="index == Schematicdata.length - 1">{{ seamremarksList[seamremarksList.length - 1] }}</span>
                                                </div>
                                                <!-- 无底部焊缝 -->
                                                <div class="topelement"
                                                    v-if="circumferential_number == 4 && Schematicdata.length - 1 != index">
                                                </div>
                                                <div class="topelement_num"
                                                    v-if="circumferential_number == 4 && Schematicdata.length - 1 != index">
                                                    H{{ index + 1 }} <span v-if="index == 0">{{ seamremarksList[0] }}</span>
                                                    <span v-if="index == 1">{{ seamremarksList[1] }}</span>
                                                    <span v-if="index == 2">{{ seamremarksList[2] }}</span>
                                                    <span v-if="index == 3">{{ seamremarksList[3] }}</span>
                                                    <span v-if="index == 4">{{ seamremarksList[4] }}</span>
                                                </div>
                                            </div>
                                            <!-- <div>
                                            <div v-if="index != Schematicdata.length - 1" class="element"></div>
                                        </div> -->
                                            <!-- <div>
                                            <div v-if="Schematicdata.length == 1" style="bottom:46%" class="element">
                                            </div>
                                        </div> -->
                                            <div style="padding-top: 10px;font-size: 16px;height: 56px;">L{{ index + 1 }}
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <!-- 拼接段数 -->
                        <div class="workout_left_header">
                            <div class="flex workout_left_headerview1" style="padding-top: 10px;">
                                <div> <span>拼接段数：</span> </div>
                                <el-radio-group style="padding-top: 8px;" v-removeAriaHidden
                                    :disabled="selectlistform.layoutstatus == 1" v-model="Splicingsegments_number"
                                    @change="Splicingsegments_numberchange">
                                    <el-radio v-for="(item, index) in Splicingsegments_numberdata" :key="index"
                                        :label="item.value">{{ item.name }}</el-radio>
                                </el-radio-group>
                            </div>
                        </div>
                        <!-- 端部环缝 -->
                        <div class="workout_left_header">
                            <div class="flex workout_left_headerview1" style="padding-top: 10px;">
                                <div> <span>端部环缝：</span> </div>
                                <el-radio-group style="padding-top: 8px;" v-removeAriaHidden
                                    :disabled="selectlistform.layoutstatus == 1" v-model="circumferential_number"
                                    @change="circumferential_numberchange">
                                    <el-radio v-for="(item, index) in circumferential_numberdata" :key="index"
                                        :label="item.value">{{ item.name }}</el-radio>
                                </el-radio-group>
                            </div>
                        </div>
                        <!-- 焊缝备注 -->
                        <div class="workout_left_header">
                            <div class="flex workout_left_headerview1" style="padding-top: 15px;">
                                <div> <span>焊缝备注：</span> </div>
                                <el-select style="width: 80px;" :disabled="selectlistform.layoutstatus == 1"
                                    v-model="seamremarksnumber" size="mini" placeholder="请选择"
                                    @change="seamremarks_change">
                                    <el-option v-for="(item, index) in weldingseam" :key="index" :label="item.name"
                                        :value="index">
                                    </el-option>
                                </el-select>
                                <el-select style="width: 140px;" clearable :disabled="selectlistform.layoutstatus == 1"
                                    v-model="seamremarks" size="mini" placeholder="请选择" @change="seamremarkskeyup">
                                    <!-- <el-option label="水压端盖" value="水压端盖"></el-option> -->
                                    <el-option label="产品端盖" value="产品端盖"></el-option>
                                    <el-option label="三通" value="三通"></el-option>
                                    <el-option label="弯头" value="弯头"></el-option>
                                    <el-option label="过渡管" value="过渡管"></el-option>
                                    <el-option label="堵板" value="堵板"></el-option>
                                </el-select>
                                <!-- <el-input style="width: 130px;" :disabled="selectlistform.layoutstatus==1" maxlength="10" ref="autoFocus"
                                    @input="seamremarkskeyup" v-model="seamremarks"
                                    clearable placeholder="焊缝备注" size="mini" >
                                </el-input> -->
                            </div>
                        </div>
                        <!-- 左端 右端 输入框 -->
                        <!-- <div class="workout_left_header">
                            <div class="flex workout_left_headerview1" style="padding-top: 10px;">
                                <div> <span>左端：</span> </div>
                                <el-input style="width: 180px;" maxlength="4" :disabled="leftenddisabled" v-model="leftend" clearable placeholder="左端" size="mini"></el-input>
                            </div>
                            <div class="flex workout_left_headerview1" style="padding-top: 10px;">
                                <div> <span>右端：</span> </div>
                                <el-input style="width: 180px;" maxlength="4" :disabled="rightenddisabled" v-model="rightend" clearable placeholder="右端" size="mini"></el-input>
                            </div>
                        </div> -->
                        <!-- 左侧底部 -->
                        <div class="workout_left_header">
                            <div class="flex workout_left_headerview1" style="padding-top: 15px;">
                                <div> <span>集箱编号：</span> </div>
                                <el-select @change="momcodenumber_input" style="width: 100px"
                                    :disabled="selectlistform.layoutstatus == 1" filterable
                                    v-model="selectlistform.momcodenumber" size="mini" placeholder="集箱编号">
                                    <el-option v-for="item in queryCodeNumberList" :key="item.id"
                                        :label="item.momcodenumber" :value="item.id">
                                    </el-option>
                                </el-select>
                            </div>
                        </div>
                        <div class="workout_left_header">
                            <div class="flex workout_left_headerview1" style="padding-top: 15px;">
                                <div><span>是否合并下料：</span>
                                    <el-radio @change="isMergecutting_change" :disabled="selectlistform.layoutstatus == 1"
                                        v-model="isMergecutting" label="0">否</el-radio>
                                    <el-radio @change="isMergecutting_change" :disabled="selectlistform.layoutstatus == 1"
                                        v-model="isMergecutting" label="1">是</el-radio>
                                </div>
                                <el-button v-if="isMergecutting == '1'" style="margin-left: 50px;" type="primary"
                                    :disabled="selectlistform.layoutstatus == 1"
                                    @click="Mergecuttingmaterials">合并下料</el-button>
                                <div v-if="isMergecutting == '1'" style="padding-left: 20px">
                                    <span>零件图号：</span>{{ Mergedrawing }}
                                </div>
                                <div v-if="isMergecutting == '1'" style="padding-left: 20px"><span>集箱编号：</span></div>
                                <div v-if="isMergecutting == '1'">
                                    <el-select style="width: 100px;" @change="momcodenumber_input2"
                                        :disabled="selectlistform.layoutstatus == 1" filterable
                                        v-model="selectlistform.momcodenumber2" size="mini" placeholder="集箱编号">
                                        <el-option v-for="item in queryCodeNumberList" :key="item.id"
                                            :label="item.momcodenumber" :value="item.id">
                                        </el-option>
                                    </el-select>
                                </div>
                            </div>
                        </div>

                        <div class="workout_left_header">
                            <div class="flex workout_left_headerview1" style="padding-top: 15px;">
                                <div> <span>总长：</span> </div>
                                <el-input style="width: 180px;" :disabled="selectlistform.layoutstatus == 1"
                                    @keyup.enter.native="Totallengthkeyup" type="number" v-model="Totallength" clearable
                                    placeholder="总长" size="mini"
                                    oninput="if(isNaN(value)) { value = parseFloat(value) } if(value.indexOf('.')>0){value=value.slice(0,value.indexOf('.')+3)}"></el-input>
                            </div>
                        </div>

                        <div class="workout_left_header">
                            <div class="flex workout_left_headerview1" style="padding-top: 15px;">
                                <div> <span>分段长度：</span> </div>
                                <el-select style="width: 80px;" :disabled="selectlistform.layoutstatus == 1"
                                    v-model="subsectionnummber" size="mini" placeholder="请选择">
                                    <el-option v-for="(item, index) in Schematicdata_right" :key="index"
                                        :label="item.name + '段'" :value="index">
                                    </el-option>
                                </el-select>
                                <el-input style="width: 130px;" :disabled="selectlistform.layoutstatus == 1" maxlength="7"
                                    ref="autoFocus" @keyup.enter.native="subsectionlengthkeyup"
                                    v-model="subsectionlength" clearable placeholder="分段长度" size="mini"
                                    oninput="if(isNaN(value)) { value = parseFloat(value) } if(value.indexOf('.')>0){value=value.slice(0,value.indexOf('.')+3)}">
                                </el-input>
                                <el-input style="width: 130px;" maxlength="7" :disabled="selectlistform.layoutstatus == 1"
                                    @keyup.enter.native="subsectionweightkeyup" ref="autoFocusweight"
                                    v-model="subsectionweight"
                                    oninput="if(isNaN(value)) { value = parseFloat(value) } if(value.indexOf('.')>0){value=value.slice(0,value.indexOf('.')+3)}"
                                    clearable placeholder="分段重量" size="mini">
                                </el-input>
                            </div>
                        </div>
                        <el-table :data="import_Data" :border="true" :header-cell-style="tableHeaderColor"
                            header-row-class-name="table-title" stripe>
                            <el-table-column v-for="(item, indexs) in gp_tableHand" header-align="center"
                                :label="item.lm" :prop="item.zd" align="center" :key="indexs">
                            </el-table-column>

                        </el-table>
                        <div class="workout_left_header" style="border-bottom: none;">
                            <div style="padding: 10px 0;font-weight: 600">操作记录</div>
                        </div>
                        <el-table :data="Operationrecords" :border="true" :header-cell-style="tableHeaderColor"
                            header-row-class-name="table-title" stripe>
                            <el-table-column label="绘制" prop="username" align="center"></el-table-column>
                            <el-table-column label="审核" prop="shenhe" align="center"></el-table-column>
                            <el-table-column label="操作者" prop="czz" align="center"></el-table-column>
                            <el-table-column label="绘制日期" prop="datatime" align="center"></el-table-column>
                        </el-table>
                    </div>
                    <div class="workout_right_view">
                        <div class="workout_left_header" style="padding-top: 15px;">
                            <div class="flex workout_left_headerview1" style="margin-right: 20px;">
                                <div><span>部门：</span>{{momFactoryShortName}}</div>
                            </div>
                            <div class="flex workout_left_headerview1" style="margin-right: 20px;">
                                <div> <span>编制：</span> {{ selectlistform.username || '-' }}</div>
                            </div>
                            <div class="flex workout_left_headerview1">
                                <div> <span>日期：</span> </div>
                                <el-date-picker :disabled="selectlistform.layoutstatus == 1" style="width: 150px;"
                                    @change="datatime_change" v-model="datatime" type="date" placeholder="选择日期">
                                </el-date-picker>
                            </div>
                        </div>
                        <!-- 筒节工序 -->
                        <div class="workout_left_header" v-if="selectlistform.layoutstatus == 1"
                            style="border-bottom: none;">
                            <div style="padding: 10px 0;font-weight: 600">筒节工序</div>
                        </div>
                        <div class="workout_left_header" v-if="selectlistform.layoutstatus == 1"
                            style="border-bottom: none;">
                            <div class="flex workout_left_headerview1">
                                <div> <span>工序模版：</span> </div>
                                <el-select style="width: 240px;" disabled v-model="Defaultprocesstj" size="mini"
                                    placeholder="工序模版">
                                    <el-option v-for="item in Defaultprocessdatatj" :key="item.value"
                                        :label="item.label" :value="item.value">
                                    </el-option>
                                </el-select>
                            </div>
                        </div>
                        <el-table v-if="selectlistform.layoutstatus == 1" :data="Simplifiedprocess_data" height="250px"
                            :border="true" :header-cell-style="tableHeaderColor" header-row-class-name="table-title"
                            stripe>
                            <el-table-column align="center" type="index" label="序号" width="50"></el-table-column>
                            <el-table-column label="工序" prop="momprocessname" align="center">
                            </el-table-column>
                            <el-table-column label="工序编码" prop="momprocesscode" align="center">
                            </el-table-column>
                            <el-table-column label="工时" prop="momhjmanhour" align="center">
                                <template slot-scope="{row}">
                                    <span v-if="selectlistform.layoutstatus == 0">{{ row.momhjmanhour }}</span>
                                    <el-input v-else style="width:100%;" type="number" maxlength="6"
                                        v-model="row.momhjmanhour"
                                        oninput="if(isNaN(value)) { value = parseFloat(value) } if(value.indexOf('.')>0){value=value.slice(0,value.indexOf('.')+3)}"
                                        clearable placeholder="工时" size="mini"></el-input>
                                </template>
                            </el-table-column>

                        </el-table>
                        <!-- 筒身拼接工序 -->
                        <div class="workout_left_header" style="border-bottom: none;">
                            <div style="padding: 10px 0;font-weight: 600">筒身拼接工序</div>
                        </div>
                        <!-- <div class="workout_left_header" style="border-bottom: none;">
                            <div class="flex workout_left_headerview1">
                                <div> <span>工序模版：</span> </div>
                                <el-select style="width: 240px;" :disabled="!selectlistform.momcodenumber"
                                    @change="Defaultprocessdata_change" v-model="Defaultprocess" size="mini"
                                    placeholder="工序模版">
                                    <el-option v-for="item in Defaultprocessdata" :key="item.value" :label="item.label"
                                        :value="item.value">
                                    </el-option>
                                </el-select>
                            </div>
                        </div> -->
                        <el-table :data="Splicingdata" v-if="checked == false" height="400px" :border="true"
                            :header-cell-style="tableHeaderColor" header-row-class-name="table-title" stripe>
                            <el-table-column align="center" type="index" label="序号" width="50"></el-table-column>
                            <el-table-column label="工序" prop="momprocessname" align="center">
                            </el-table-column>
                            <el-table-column label="工时(分钟)" prop="momhjmanhour" align="center">
                                <template slot-scope="{row}">
                                    <span v-if="selectlistform.layoutstatus == 0">{{ row.momhjmanhour }}</span>
                                    <el-input v-else style="width:100%;" type="number" maxlength="6"
                                        v-model="row.momhjmanhour"
                                        oninput="if(isNaN(value)) { value = parseFloat(value) } if(value.indexOf('.')>0){value=value.slice(0,value.indexOf('.')+3)}"
                                        clearable placeholder="工时" size="mini"></el-input>
                                </template>
                            </el-table-column>
                            <el-table-column label="操作" width="100" prop="" align="center">
                                <template slot-scope="scope">
                                    <el-button style="background-color: red;border: 1px solid red"
                                        @click="Splicingdata_del(scope)">删除</el-button>
                                </template>
                            </el-table-column>
                        </el-table>
                        <!-- 备注 -->
                        <div class="workout_left_header">
                            <div class="flex workout_left_headerview1" style="padding-top: 10px;">
                                <div> <span>备注：</span> </div>
                                <el-input type="textarea" style="width: 380px;" :rows="2" placeholder="备注"
                                    v-model="momnotes">
                                </el-input>
                                <!-- <el-input style="width: 380px;" v-model="momnotes" clearable placeholder="备注" size="mini"></el-input> -->
                            </div>
                        </div>
                        <!-- <el-table :data="Splicingdata2" v-if="checked == true" height="350px" :border="true"
                            :header-cell-style="tableHeaderColor" header-row-class-name="table-title" stripe>
                            <el-table-column align="center" type="index" label="序号" width="50"></el-table-column>
                            <el-table-column label="工序" prop="momprocessname" align="center">
                                <template slot-scope="{row}">
                                    <el-select v-model="row.momprocessname" style="width: 96%;" filterable size="mini"
                                        placeholder="工序">
                                        <el-option v-for="item in queryStandardProcessList" :key="item.momprocessid"
                                            :label="item.momprocessname" :value="item.momprocessid">
                                        </el-option>
                                    </el-select>
                                </template>
                            </el-table-column>
                            <el-table-column label="工时(分钟)" width="150" prop="workinghours" align="center">
                                <template slot-scope="{row}">
                                    <el-input style="width:100%;" type="number" maxlength="4" v-model="row.workinghours"
                                        oninput="value=value.replace(/[^\d]/g,'')" clearable placeholder="工时"
                                        size="mini"></el-input>
                                </template>
                            </el-table-column>
                        </el-table> -->
                        <!-- 拼接图 -->
                        <div style="text-align: center;padding: 10px;">{{ this.import_Data[0].title1 }}</div>
                        <div class="Schematic_diagram_view">
                            <div style="width: 100%;">
                                <div class="Schematic_diagram" style="height: 30px;border-top: none">
                                    <div class="Schematic_center_view" style="height: 30px"
                                        v-for="(item, index) in Schematicdata" :key="index"
                                        :style="{ width: circumferential_width + '%', 'border-right': (index < Schematicdata.length - 1 && Schematicdata.length > 1 ? '' : '#999') }">
                                        <div style="border-bottom: 1px solid #fff;height: 0">
                                            <!-- 右 -->
                                            <div class="topelement" v-if="circumferential_number == 2"></div>
                                            <div class="topelement_num" v-if="circumferential_number == 2">
                                                <!-- {{ MaxCodeList[index] }} -->
                                                  <input style="width:60px" type="number" v-model="MaxCodeList[index]">
                                                A 
                                                <span v-if="index == 0">{{ seamremarksList[0] }}</span>
                                                <span v-if="index == 1">{{ seamremarksList[1] }}</span>
                                                <span v-if="index == 2">{{ seamremarksList[2] }}</span>
                                                <span v-if="index == 3">{{ seamremarksList[3] }}</span>
                                                <span v-if="index == 4">{{ seamremarksList[4] }}</span>
                                                <span v-if="index == 5">{{ seamremarksList[5] }}</span>
                                            </div>
                                            <!-- 左 -->
                                            <div class="topelement2" v-if="circumferential_number == 1"></div>
                                            <div class="topelement_num2" v-if="circumferential_number == 1">
                                                <!-- {{ MaxCodeList[index] }} -->
                                                   <input style="width:60px" type="number" v-model="MaxCodeList[index]">
                                                A <span
                                                    v-if="index == 0">{{ seamremarksList[0] }}</span>
                                                <span v-if="index == 1">{{ seamremarksList[1] }}</span>
                                                <span v-if="index == 2">{{ seamremarksList[2] }}</span>
                                                <span v-if="index == 3">{{ seamremarksList[3] }}</span>
                                                <span v-if="index == 4">{{ seamremarksList[4] }}</span>
                                                <span v-if="index == 5">{{ seamremarksList[5] }}</span>
                                            </div>
                                            <!-- 两端 -->
                                            <div class="topelement2" v-if="circumferential_number == 3"></div>
                                            <div class="topelement_num2" v-if="circumferential_number == 3">
                                                <!-- {{
                                                MaxCodeList[index]}} -->
                                                <input style="width:60px" type="number" v-model="MaxCodeList[index]">
                                                A
                                                <span v-if="index == 0">{{ seamremarksList[0] }}</span>
                                                <span v-if="index == 1">{{ seamremarksList[1] }}</span>
                                                <span v-if="index == 2">{{ seamremarksList[2] }}</span>
                                                <span v-if="index == 3">{{ seamremarksList[3] }}</span>
                                                <span v-if="index == 4">{{ seamremarksList[4] }}</span>
                                                <span v-if="index == 5">{{ seamremarksList[5] }}</span>
                                            </div>
                                            <div class="topelement"
                                                v-if="circumferential_number == 3 && Schematicdata.length - 1 == index">
                                            </div>
                                            <div class="topelement_num"
                                                v-if="circumferential_number == 3 && Schematicdata.length - 1 == index">
                                                <!-- {{ MaxCodeList[MaxCodeList.length-1] }} -->
                                                <input style="width:60px" type="number" v-model="MaxCodeList[MaxCodeList.length-1]">
                                                A <span
                                                    v-if="index == Schematicdata.length - 1">{{ seamremarksList[seamremarksList.length - 1] }}</span>
                                            </div>
                                            <!-- 无底部焊缝 -->
                                            <div class="topelement"
                                                v-if="circumferential_number == 4 && Schematicdata.length - 1 != index">
                                            </div>
                                            <div class="topelement_num"
                                                v-if="circumferential_number == 4 && Schematicdata.length - 1 != index">
                                                <!-- {{ MaxCodeList[index] }} -->
                                                <input style="width:60px" type="number" v-model="MaxCodeList[index]">
                                                A <span
                                                    v-if="index == 0">{{ seamremarksList[0] }}</span>
                                                <span v-if="index == 1">{{ seamremarksList[1] }}</span>
                                                <span v-if="index == 2">{{ seamremarksList[2] }}</span>
                                                <span v-if="index == 3">{{ seamremarksList[3] }}</span>
                                                <span v-if="index == 4">{{ seamremarksList[4] }}</span>
                                            </div>
                                        </div>
                                        <!-- <div>
                                            <div v-if="index != Schematicdata.length - 1" class="element"></div>
                                        </div>
                                        <div>
                                            <div v-if="Schematicdata.length == 1" style="bottom:46%" class="element">
                                            </div>
                                        </div> -->
                                        <div style="height: 18px;">{{ item.name }}</div>
                                    </div>
                                    <!-- 底部左右线箭头 -->
                                    <!-- <div class="Schematic_diagrambottom">
                                        <i class="el-icon-back"></i>
                                        <div></div>
                                        <i class="el-icon-right"></i>
                                    </div> -->
                                </div>
                                <!-- <div style="text-align: center;">L</div>   -->
                            </div>
                        </div>
                        <!-- <div class="workout_and_view2">
                            <div class="flex workcenter">
                                <div class="workout_and_venter_view" v-for="(item, index) in Schematicdata" :key="index"
                                    :style="{ width: circumferential_width + '%' }">
                                    <div>{{ item.name }}</div>
                                    <div class="workout_and_shuright"></div>
                                </div>
                            </div>
                            <div class="workout_and_view">
                                <div class="workout_and_shu"></div>
                            </div>
                        </div>
                        <div class="workout_left_header"
                            style="border-bottom: none;justify-content: space-between;width: 100%;padding-top: 40px;">
                            <div class="workout_and" v-if="circumferential_number == 4"></div>
                            <div class="workout_and" v-else>
                                <div v-if="circumferential_number == 1 || circumferential_number == 3">A94711A</div>
                            </div>

                            <div class="workout_and" v-for="(item, index) in Schematicdata" :key="index">
                                <div>拼
                                    <span v-if="seamremarksList[index]">_{{ seamremarksList[index] }}</span>
                                </div>
                                <div v-if="circumferential_number == 1 || circumferential_number == 3">A9471{{ index + 2
                                    }}A
                                </div>
                                <div v-if="circumferential_number == 2 || circumferential_number == 4">A9471{{ index + 1
                                    }}A
                                </div>

                            </div>
                            <div class="workout_and" v-if="circumferential_number == 4"></div>
                            <div class="workout_and" v-else>
                                <div v-if="circumferential_number == 2">A9471{{ Schematicdata.length + 1 }}A</div>
                                <div v-if="circumferential_number == 3">A9471{{ Schematicdata.length + 2 }}A</div>
                            </div>
                        </div> -->

                    </div>
                </div>
            </div>
            <span slot="footer" class="dialog-footer">
                <el-button :disabled="loading" @click="Benddataworkout_close">取 消</el-button>
                <el-button :disabled="loading" type="primary" @click="Benddataworkout_submit">保 存</el-button>
            </span>
        </el-dialog>
        <!-- 合并下料选择的弹窗 -->
        <el-dialog title="合并下料" :visible.sync="Mergecutting" width="85%" center :close-on-click-modal="false"
            :show-close="false" top="4vh" v-loading="loading" element-loading-text="加载中...">
            <el-table :data="tableData" :border="true" height="63vh" :header-cell-style="tableHeaderColor" ref="ELTABLE"
                @row-click="handleSelectionChange" header-row-class-name="table-title" stripe>
                <el-table-column width="50" label="选择" align="center">
                    <template slot-scope="{ row }">
                        <el-checkbox v-model="row.isChecked" @change="handleSelectionChange(row)" />
                    </template>
                </el-table-column>
                <el-table-column type="index" width="50" align="center" label="序号"></el-table-column>
                <el-table-column label="工号" align="center" width="100" prop="momjobnumber" resizable></el-table-column>
                <el-table-column label="部件图号" align="center" prop="mompartdrawingnumber" resizable></el-table-column>
                <el-table-column label="零件图号" align="center" prop="drawing" resizable></el-table-column>
                <el-table-column label="材质" align="center" prop="material" width="140" resizable></el-table-column>
                <el-table-column label="外径" align="center" prop="outDiameter" resizable></el-table-column>
                <el-table-column label="壁厚" align="center" prop="wallThickness" resizable></el-table-column>
                <el-table-column label="数量" align="center" prop="qty" resizable></el-table-column>
                <el-table-column label="物料类别" align="center" prop="ljlb" resizable></el-table-column>
                <!-- <el-table-column label="批次号" align="center" prop="batchno" resizable></el-table-column> -->
            </el-table>
            <div style="height: 10px;"></div>
            <el-pagination :total="total" :current-page="currentPage" :page-size="pageSize"
                @current-change="(e) => currentnumber(e)" layout="total,prev, pager, next" background></el-pagination>
            <span slot="footer" class="dialog-footer">
                <el-button :disabled="loading" @click="Mergecutting_submit(1)">取 消</el-button>
                <el-button :disabled="loading" type="primary" @click="Mergecutting_submit(2)">保 存</el-button>
            </span>
        </el-dialog>
    </div>
</template>

<script>
import VTable from "@/components/Table_Component/Table_Component.vue";
import util from '@/utils/utils.js'
import { downloadPDF } from '@/utils/pdf.js'
import html2canvas from 'html2canvas';
import axios from 'axios';
import { Number } from "core-js";
export default {
    components: {
        VTable
    },
    directives: {
        removeAriaHidden: {
            inserted(el) {
                // 移除 aria-hidden 属性以改善可访问性
                if (el.hasAttribute('aria-hidden')) {
                    el.removeAttribute('aria-hidden');
                }
                // 同时移除子元素的 aria-hidden 属性
                const children = el.querySelectorAll('[aria-hidden]');
                children.forEach(child => {
                    child.removeAttribute('aria-hidden');
                });
            },
            update(el) {
                // 在更新时也移除 aria-hidden 属性
                if (el.hasAttribute('aria-hidden')) {
                    el.removeAttribute('aria-hidden');
                }
                const children = el.querySelectorAll('[aria-hidden]');
                children.forEach(child => {
                    child.removeAttribute('aria-hidden');
                });
            }
        }
    },
    data() {
        return {
            momFactoryShortName:'',  //车间名称
            Mergecutting: false,   //合并下料弹窗
            tableData: [],  //合并下料弹窗列表
            currentPage: 1,
            pageSize: 10,
            total: 0,   //总数
            Mergeid: '',  //合并排料选择的ID
            Mergedrawing: '',  //零件图号
            Mergemomcodenumber: '',  //集箱编号
            handlerowdata: {},
            isMergecutting: '0',  //是否合并 0否 1 是
            tableHeight:'',

            seamremarksnumber: 0, //焊缝备注选择的下标
            seamremarks: '', //焊缝备注输入字段
            seamremarksList: [''],   //焊缝存储字段
            loading: false,
            leftend: '',  //左端
            rightend: '',  //右端
            momnotes: '',  //备注
            leftenddisabled: false,
            rightenddisabled: false,

            selectlistform: {},  //上个页面的数据
            fileListyuancail: [],   //上传文件数据
            Schematicdata: [{ name: 'A' }],  //示意图数据
            Schematicdata_right: [{ name: 'A' }],  //右侧示意图数据
            Splicingdata: [],   //右侧已选工序后table
            Simplifiedprocess_data: [], //筒节工序列表数据
            Splicingdata2: [],   //手动新增table数据
            queryStandardProcessList: [],  //手动新增的工序下拉数据
            checked: false,   //按拼接工艺
            Defaultprocess: '',  //筒身工序模版选择的ID
            Defaultprocesstj: '',  //筒节工序模版选择的ID
            Defaultprocessdata: [],
            Defaultprocessdatatj: [],  //筒节下拉数据
            datatime: '',  //日期
            Totallength: '',   //总长
            subsectionlength: '', //分段长度输入框
            subsectionweight: '',  //分段重量
            Operationrecords: [],   //操作记录
            gp_tableHand: [{
                lm: '集箱编号',
                zd: 'title1'
            }, {
                lm: 'L',
                zd: 'title2'
            }, {
                lm: 'A',
                zd: 'title3'
            }],
            import_Data: [{
                title1: '-',
                title2: '',
                title3: ''
            }, {
                title1: '重量(吨)',
                title2: '',
                title3: ''
            }],
            subsectionnummber: 0,
            subsectiondata: [
                {
                    value: 1,
                    label: 'A段'
                },
                {
                    value: 2,
                    label: 'B段'
                }
            ],
            circumferential_width: 100,
            circumferential_number: 1,  //端部环缝
            circumferential_numberdata: [{
                value: 1,
                name: '左端'
            }, {
                value: 2,
                name: '右端'
            }, {
                value: 3,
                name: '两端'
            }, {
                value: 4,
                name: '无端部焊缝'
            }],
            nos: 0,
            Splicingsegments_number: 1,   //拼接段数据
            Splicingsegments_numberdata: [{
                value: 1,
                name: '整段'
            }, {
                value: 2,
                name: '二段'
            }, {
                value: 3,
                name: '三段'
            }, {
                value: 4,
                name: '四段'
            }, {
                value: 5,
                name: '五段'
            }, {
                value: 6,
                name: '六段'
            }, {
                value: 7,
                name: '七段'
            },],
            saveTSDataform: {},
            Simplifiedbodyworkout: false,   //编制弹窗
            Simplifiedbody: false,  //上传弹窗
            Benddata_data: [],
            loading: false,
            pljlbid: '',   //排料主表id
            queryCodeNumberList: [],  //集装箱下拉数据
            momcodenumbername: '',
            Benddata_columns: [
                {
                    label: "编号",
                    prop: "mombendnumber",
                    align: "center",
                    slot: 'mombendnumber'
                },
                {
                    label: "工号",
                    align: "center",
                    prop: "momstraightlength",
                    slot: 'momstraightlength'
                },
                {
                    label: "部件图号",
                    prop: "momcorner",
                    align: "center",
                    slot: 'momcorner'
                },
                {
                    label: "利用率",
                    prop: "momcurvedangle",
                    align: "center",
                    slot: 'momcurvedangle'
                },
                {
                    label: "定额重量",
                    prop: "momclr",
                    align: "center",
                    slot: 'momclr'
                },
                {
                    label: "定额长度",
                    prop: "mompipelength",
                    align: "center",
                    slot: 'mompipelength'
                },
                {
                    label: "根数",
                    prop: "momouterdiameter",
                    align: "center",
                    slot: 'momouterdiameter'
                },
                {
                    label: "材质",
                    prop: "momtaillength",
                    align: "center",
                    slot: 'momtaillength'
                },
                {
                    label: "材料规格",
                    prop: "mompipematerial",
                    align: "center",
                    slot: 'mompipematerial'
                },
                {
                    label: "发料总长",
                    prop: "momwallthickness",
                    align: "center",
                    slot: 'momwallthickness'
                },
                {
                    label: "实际用料",
                    prop: "momcompdrawingno",
                    align: "center",
                    slot: 'momcompdrawingno'
                },

            ],
            weldingseam: [{ name: 'H1' }],
            weldseamtypeList: ['工艺焊缝'], //焊缝类型 工艺焊缝，设计焊缝     
            shelltypeList: ['筒节'], //筒节类别：筒节，三通，弯头，过渡管
            MaxCodeList: [],   //编码数组
            MaxCode: '', //获取的编码 更新用
        }
    },
    mounted() {
        // 监听浏览器窗口变化，动态计算表格高度，
        window.onresize = () => {
            return (() => {
                this.tableHeight = window.innerHeight - 170+'px'
            })()
        }
    },  
    created() {
        this.tableHeight = window.innerHeight - 170+'px'
    },
    methods: {
        captureDivAsImage(datas) {
            const loading = this.$loading({
                lock: true,
                text: "正在生成排料图...",
                spinner: "el-icon-loading",
            });
            const element = this.$refs.divToCapture; // 获取div引用
            const imageUrl = ''
            html2canvas(element).then(canvas => {
                // 你可以在这里处理canvas，例如转换成图片或直接操作DOM等。
                const imageUrl = canvas.toDataURL('image/png');
                this.imgUrl = imageUrl
                if (this.imgUrl) {
                    loading.close();
                    this.submit_data_change(datas)
                } else {
                    loading.close();
                    this.$message.error({ message: '生成排料图失败，请联系技术人员！' });
                }
            });
        },
        // 选择是否合并下料
        isMergecutting_change(e) {
            if (e == 1) {
                this.selectlistform.momcodenumber2 = ''
                this.Mergeid = '',
                    this.Mergedrawing = ''
                this.Mergemomcodenumber = ''
            }
        },
        // 关闭 保存 合并排料的弹窗
        Mergecutting_submit(e) {
            if (e == 1) {
                this.Mergecutting = false
            } else {
                if (!this.handlerowdata.id) {
                    this.$message.error({ message: '请选择需要合并下料的数据！' }); return
                }
                this.Mergecutting = false
                this.Mergeid = this.handlerowdata.id,
                    this.Mergedrawing = this.handlerowdata.drawing
            }
        },
        // 合并下料选择的数据
        handleSelectionChange(row) {
            if (!row.isChecked) {
                this.tableData.map((item) => {
                    if (item.id != row.id) {
                        this.$set(item, "isChecked", false);
                    } else {
                        this.$set(item, "isChecked", true);
                    }
                });
            }
            this.handlerowdata = row
        },
        // 获取合并下料选择的列表数据
        async getData() {
            let selectdata = window.localStorage.getItem("selectDataList");
            selectdata = JSON.parse(selectdata)
            let [momjobnumbers, mompartsdrawingnumbers, momproductionorderid, ids, Material_specifications, mompljlbid, momjobnumber, mompartdrawingnumber] = [[], [], [], [], '', '',]
            if (selectdata.length > 0) {
                selectdata.forEach((item, index) => {
                    if (item.momby1) {
                        Material_specifications = item.momby1 + '/' + item.momby2
                    } else {
                        Material_specifications = ''
                    }
                    mompljlbid = item.pid;
                    momjobnumbers.push(item.momjobnumber);
                    mompartsdrawingnumbers.push(item.momcomponentdrawingno || item.mompartsdrawingnumber);
                    ids.push(item.id);
                    if (item.momproductionorderid) {
                        momproductionorderid.push(item.momproductionorderid)
                    }
                });
                this.momjobnumbers = Array.from(new Set(momjobnumbers));
                this.mompartsdrawingnumbers = Array.from(new Set(mompartsdrawingnumbers));
            }
            let datas = {
                id: this.selectlistform.id,
                drawing: this.selectlistform.drawing,  //零件图号
                momjobnumber: this.selectlistform.momjobnumber,
                mompartdrawingnumber: this.selectlistform.mompartdrawingnumber,
                mompljlbid: mompljlbid,
                partorderplanid: momproductionorderid.length > 0 ? momproductionorderid.join(",") : ids.join(","),   //部件计划id
                materialspecifications: Material_specifications,
                startpage: this.currentPage,
                limitlength: this.pageSize,  //e ? 1000 : 
            };
            await this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryComponentBatchorder/0", JSON.stringify(datas)).then((res) => {
                setTimeout(() => { this.loading = false; }, 500);
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        const dataList = res.data.data || [];
                        if (Array.isArray(dataList)) {
                            dataList.forEach((item, index) => {
                                item.mommaterial = item.material
                                item.momdiameter = item.outDiameter
                                item.momwallthickness = item.wallThickness
                            });
                            this.total = res.data.total || res.data.count || res.count || 0
                            this.tableData = dataList;
                        } else {
                            this.tableData = [];
                            this.total = 0
                        }
                    } else {
                        this.tableData = [];
                        this.total = 0
                        this.$message.error(res.data.message || res.data.info || '查询失败！');
                    }
                } else {
                    this.$message.error(res.info);
                    this.tableData = [];
                    this.total = 0
                }
            });
        },
        // 合并下料弹窗列表分页
        currentnumber(e) {
            this.currentPage = e;
            // this.loadData(nums)
        },
        // 是否合并下料按钮
        Mergecuttingmaterials() {
            this.currentPage = 1
            this.getData()
            this.Mergecutting = true
        },
        // 焊缝备注选择段数的事件
        seamremarks_change(e) {
            this.seamremarks = this.seamremarksList[e]
        },
        // 焊缝备注输入事件
        seamremarkskeyup(e) {
            this.seamremarksList[this.seamremarksnumber] = this.seamremarks
        },
        // 工序列表删除
        Splicingdata_del(scope) {
            if (this.Splicingdata.length == 1) {
                this.$message.error({ message: '至少保留一条数据!' }); return
            }
            this.Splicingdata.splice(scope.$index, 1)
        },
        // 日期选择
        datatime_change(e) {
            if (e) { e = util.datachange2(e) }
            this.Operationrecords[0].datatime = e
        },
        // 获取排料审核的数据
        get_queryTSData() {
            const loading = this.$loading({
                lock: true,
                text: "加载中...",
                spinner: "el-icon-loading",
            });
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryTSData/" + this.selectlistform.id, {
            }).then((res) => {
                loading.close();
                // console.log('获取排料审核的数据',res)
                if (res.status === 200) {
                    if (res.data.status == 200) {
                        const data = res.data.data || {};
                        this.saveTSDataform = data
                        this.isMergecutting = data.momishpxl;  //是否合并下料
                        this.Operationrecords[0].username = data.drawworker; //绘制人
                        this.selectlistform.username = data.drawworker; //绘制人
                        this.Splicingsegments_number = Number(data.nocount);  //拼接段
                        this.Mergedrawing = data.momcomponentdrawingno;  //合并下料的零件图号
                        this.Splicingsegments_numberchange(data.nocount);  //获取到段数后拼装数据展示示意图
                        this.circumferential_number = Number(data.topseam);  //端部
                        this.Totallength = Number(data.totallength);  //总长度
                        this.Totallengthkeyup();  //执行总长度回车事件
                        this.selectlistform.momcodenumber = data.collectno; //集箱ID
                        this.selectlistform.momcodenumber2 = data.mombhbzmxid1; //合并下料集箱ID
                        if (data.collectno) {
                            this.momcodenumber_input(data.collectno);  //获取到集箱ID后解析集箱名称
                        }
                        if (data.mombhbzmxid1) {
                            this.momcodenumber_input2(data.mombhbzmxid1);  //获取到集箱ID后解析集箱名称
                        }
                        if (data.codes) {
                            data.codesList = data.codes.split(',')
                            this.MaxCodeList = data.codesList
                        }
                        this.datatime = data.drawtime || '';  //日期
                        this.Operationrecords[0].datatime = data.drawtime || '';  //操作记录的日期
                        this.momnotes = data.momnotes
                        this.leftend = data.leftend
                        this.rightend = data.rightend
                        // 判断是否有焊缝备注
                        if (data.leftend) {
                            this.seamremarksList = data.leftend.split(',')
                        }
                        // 总重量
                        this.import_Data[1].title2 = data.momtotalweight || ""
                        // 分段重量
                        if (data.momweights) {
                            data.momweightslist = data.momweights.split(',')
                            if (data.momweightslist.length == 1) {
                                this.import_Data[1].title3 = data.momweightslist[0]
                            }
                            if (data.momweightslist.length == 2) {
                                this.import_Data[1].title3 = data.momweightslist[0]
                                this.import_Data[1].title4 = data.momweightslist[1]
                            }
                            if (data.momweightslist.length == 3) {
                                this.import_Data[1].title3 = data.momweightslist[0]
                                this.import_Data[1].title4 = data.momweightslist[1]
                                this.import_Data[1].title5 = data.momweightslist[2]
                            }
                            if (data.momweightslist.length == 4) {
                                this.import_Data[1].title3 = data.momweightslist[0]
                                this.import_Data[1].title4 = data.momweightslist[1]
                                this.import_Data[1].title5 = data.momweightslist[2]
                                this.import_Data[1].title6 = data.momweightslist[3]
                            }
                            if (data.momweightslist.length == 5) {
                                this.import_Data[1].title3 = data.momweightslist[0]
                                this.import_Data[1].title4 = data.momweightslist[1]
                                this.import_Data[1].title5 = data.momweightslist[2]
                                this.import_Data[1].title6 = data.momweightslist[3]
                                this.import_Data[1].title7 = data.momweightslist[4]
                            }
                            if (data.momweightslist.length == 6) {
                                this.import_Data[1].title3 = data.momweightslist[0]
                                this.import_Data[1].title4 = data.momweightslist[1]
                                this.import_Data[1].title5 = data.momweightslist[2]
                                this.import_Data[1].title6 = data.momweightslist[3]
                                this.import_Data[1].title7 = data.momweightslist[4]
                                this.import_Data[1].title8 = data.momweightslist[5]
                            }
                        }
                        // 分段长度
                        if (data.lengths) {
                            data.lengthslist = data.lengths.split(',')
                            if (data.lengthslist.length == 1) {
                                this.import_Data[0].title3 = data.lengthslist[0]
                            }
                            if (data.lengthslist.length == 2) {
                                this.import_Data[0].title3 = data.lengthslist[0]
                                this.import_Data[0].title4 = data.lengthslist[1]
                            }
                            if (data.lengthslist.length == 3) {
                                this.import_Data[0].title3 = data.lengthslist[0]
                                this.import_Data[0].title4 = data.lengthslist[1]
                                this.import_Data[0].title5 = data.lengthslist[2]
                            }
                            if (data.lengthslist.length == 4) {
                                this.import_Data[0].title3 = data.lengthslist[0]
                                this.import_Data[0].title4 = data.lengthslist[1]
                                this.import_Data[0].title5 = data.lengthslist[2]
                                this.import_Data[0].title6 = data.lengthslist[3]
                            }
                            if (data.lengthslist.length == 5) {
                                this.import_Data[0].title3 = data.lengthslist[0]
                                this.import_Data[0].title4 = data.lengthslist[1]
                                this.import_Data[0].title5 = data.lengthslist[2]
                                this.import_Data[0].title6 = data.lengthslist[3]
                                this.import_Data[0].title7 = data.lengthslist[4]
                            }
                            if (data.lengthslist.length == 6) {
                                this.import_Data[0].title3 = data.lengthslist[0]
                                this.import_Data[0].title4 = data.lengthslist[1]
                                this.import_Data[0].title5 = data.lengthslist[2]
                                this.import_Data[0].title6 = data.lengthslist[3]
                                this.import_Data[0].title7 = data.lengthslist[4]
                                this.import_Data[0].title8 = data.lengthslist[5]
                            }
                        }
                        // if (data.tjprocessTemplate) {
                        //     this.Defaultprocesstj = data.tjprocessTemplate.id || ''
                        //     if (data.tjprocessTemplate.detailList && data.tjprocessTemplate.detailList.length > 0) {
                        //         data.tjprocessTemplate.detailList.forEach(item => {
                        //             item.momhjmanhour = item.momhjmanhour || 0
                        //             item.momhjmanhour = item.momhjmanhour.toFixed(2)
                        //             item.momhjmanhour = Math.ceil(item.momhjmanhour)
                        //         })
                        //     }
                        //     this.Simplifiedprocess_data = data.tjprocessTemplate.detailList
                        // }
                        // if (data.tsprocessTemplate) {
                        //     this.Defaultprocess = data.tsprocessTemplate.id || ''
                        //     if (data.tsprocessTemplate.detailList && data.tsprocessTemplate.detailList.length > 0) {
                        //         data.tsprocessTemplate.detailList.forEach(item => {
                        //             item.momhjmanhour = item.momhjmanhour || 0
                        //             // item.momhjmanhour=Number(item.momhjmanhour)*Number(this.Splicingsegments_number)
                        //             item.momhjmanhour = item.momhjmanhour.toFixed(2)
                        //             item.momhjmanhour = Math.ceil(item.momhjmanhour)
                        //         })
                        //     }
                        //     this.Splicingdata = data.tsprocessTemplate.detailList
                        // }
                        // this.leftright()
                        this.leftenddisabled = true
                        this.leftenddisabled = true
                    } else {
                        this.$notify.error({ title: '错误', message: res.data.message || res.data.info || '查询失败！' });
                    }
                } else {
                    this.$notify.error({ title: '错误', message: res.info });
                }
            });
        },
        // 集箱编号去重
        uniquequeryCodeNumber(array) {
            const map = new Map();
            return array.filter(obj => !map.has(obj.momcodenumber) && map.set(obj.momcodenumber, 1));
        },
        // 获取编码
        getMaxCode() {
            if (this.selectlistform.layoutstatus != 0) {
                return
            }
            const loading = this.$loading({
                lock: true,
                text: "查询中...",
                spinner: "el-icon-loading",
            });
            let arrselectData = window.localStorage.getItem("selectData");
            let selectData = JSON.parse(arrselectData);
            this.$http.get("/api/dgmompt/dgmomgl/v1.0/Material/getMaxCode/" + selectData[0].id).then((res) => {
                loading.close();
                // console.log('获取编码',res);
                if (res.status === 200) {
                    if (res.data.status == 200) {
                        const code = res.data.data || res.data || 0
                        this.MaxCode = Number(code) + 1
                        this.MaxCodeList = [this.MaxCode]
                    } else {
                        this.$message.error({ title: '错误', message: res.data.message || res.data.info || '查询失败！' });
                    }
                } else {
                    this.$message.error({ title: '错误', message: res.info });
                }
            });
        },
        // 获取集箱编号
        get_queryCodeNumberList() {
            let arrselectData = window.localStorage.getItem("selectData");
            let selectData = JSON.parse(arrselectData);
            let ljpid = window.localStorage.getItem("mompljlbid");
            let partplanid = this.selectlistform.layoutstatus == 0 ? ljpid : selectData[0].momproductionorderid
            this.$http.get("/api/dgmompt/dgmomgl/v1.0/Material/queryCodeNumberList?partplanid=" + partplanid + '&compDrawNo=' + this.selectlistform.drawing,
            ).then((res) => {
                if (res.status === 200) {
                    if (res.data.status == 200) {
                        const dataList = res.data.data || [];
                        if (dataList && dataList.length > 0) {
                            const uniqueData = this.uniquequeryCodeNumber(dataList)
                            this.queryCodeNumberList = uniqueData;
                        } else {
                            this.queryCodeNumberList = [];
                        }
                    } else {
                        this.queryCodeNumberList = [];
                        this.$notify.error({
                            title: '错误',
                            message: res.data.message || res.data.info || '查询失败！'
                        });
                    }
                } else {
                    this.queryCodeNumberList = [];
                    this.$notify.error({
                        title: '错误',
                        message: res.info
                    });
                }
            });
        },
        // 合并下料选择机箱编号
        momcodenumber_input2(e) {
            var index = this.queryCodeNumberList.findIndex(function (item) {
                return item.id === e;
            });
            if (this.selectlistform.momcodenumber == e) {
                this.Mergemomcodenumber = ''
                this.selectlistform.momcodenumber2 = ''
                this.$message.error({ message: '不能选择重复的集箱编号' }); return
            } else {
                if (this.queryCodeNumberList.length > 0) {
                    this.selectlistform.Mergemomcodenumber = this.queryCodeNumberList[index].momcodenumber
                    this.Mergemomcodenumber = this.queryCodeNumberList[index].momcodenumber
                    if (this.momcodenumbername) {
                        this.import_Data[0].title1 = this.momcodenumbername + '_' + this.Mergemomcodenumber
                    }
                }

            }
        },
        // 集箱编号输入事件
        momcodenumber_input(e) {
            var index = this.queryCodeNumberList.findIndex(function (item) {
                return item.id === e;
            });
            if (index >= 0) {
                if (this.queryCodeNumberList[index].momcodenumber == this.Mergemomcodenumber) {
                    this.selectlistform.momcodenumber = ''
                    this.$message.error({ message: '不能选择重复的集箱编号' }); return
                }
                this.momcodenumbername = this.queryCodeNumberList[index].momcodenumber
                if (this.Mergemomcodenumber) {
                    this.import_Data[0].title1 = this.momcodenumbername + '_' + this.Mergemomcodenumber
                } else {
                    this.import_Data[0].title1 = this.momcodenumbername ? this.momcodenumbername : '-'
                }

                if (this.selectlistform.plmguige) {
                    this.selectlistform.plmguige = this.selectlistform.plmguige.split('=')[0] + '=' + this.queryCodeNumberList[index].momlength
                    this.selectlistform.lengthNum = this.queryCodeNumberList[index].momlength
                }
            }

        },
        // 选择默认工序根据id查询模版
        Defaultprocessdata_change(e) {
            const loading = this.$loading({
                lock: true,
                text: "加载中...",
                spinner: "el-icon-loading",
            });
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryProcessDetailList", {
                // parentid: e,
                parentid: this.Defaultprocess,
                mommaterial:this.selectlistform.material,
                momcomponentgid: this.selectlistform.componentgid,
                momlength: this.selectlistform.lengthNum
            }).then((res) => {
                loading.close();
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        const dataList = res.data.data || [];
                        if (dataList && dataList.length > 0) {
                            dataList.forEach((item) => {
                                if (this.selectlistform.layoutstatus == '0') {
                                    // item.momhjmanhour2 = item.momhjmanhour || 0
                                    item.momhjmanhour = item.momhjmanhour || 0
                                    // if (res.nos > 1) {
                                    //     this.nos = res.nos
                                    //     item.momhjmanhour = Number(item.momhjmanhour2) / (res.nos - 1)
                                    // } else {
                                    //     this.nos = (res.nos)
                                    //     item.momhjmanhour = (Number(item.momhjmanhour2) / (res.nos)) * 0
                                    // }
                                    // if(item.momprocesscode=='5.1.030'||item.momprocesscode=='J212990601'){
                                    //     item.momhjmanhour=240*Number(this.Splicingsegments_number-1)
                                    // }else{
                                    //     item.momhjmanhour=item.momhjmanhour*Number(this.Splicingsegments_number-1)
                                    // }
                                    // item.momhjmanhour = item.momhjmanhour * Number(this.Splicingsegments_number - 1)
                                    // item.momhjmanhour = item.momhjmanhour < 1 ? 0 : item.momhjmanhour
                                    // item.momhjmanhour = item.momhjmanhour.toFixed(2)
                                    // item.momhjmanhour = Math.ceil(item.momhjmanhour)
                                } else {
                                    // item.momhjmanhour2 = item.momhjmanhour || 0
                                    // item.momhjmanhour = item.momhjmanhour || 0
                                    // item.momhjmanhour = item.momhjmanhour.toFixed(2)
                                    // item.momhjmanhour = Math.ceil(item.momhjmanhour)
                                }
                            })
                        }
                        this.Splicingdata = dataList
                    } else {
                        this.Splicingdata = []
                        this.$message.error({ message: res.data.message || res.data.info || '查询失败！' });
                    }
                } else {
                    this.$message.error({ message: '系统错误，' + res.status.info });
                    this.Splicingdata = []
                }
            });
        },
        // 获取默认工序列表  筒节0  筒身1
        get_queryProcessTemplateList(e) {

            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryProcessTemplateList/" + e, {
                
            }).then((res) => {
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        const dataList = res.data.data || [];
                        if (dataList.length > 0) {
                            dataList.forEach(item => {
                                item.value = item.id,
                                    item.label = item.momprocesstemplatename
                            })
                        }
                        if (e == 0) {
                            this.Defaultprocessdatatj = dataList
                            if (dataList && dataList.length > 0 && this.selectlistform.layoutstatus == 0) {
                                this.Defaultprocesstj = dataList[0].id
                               
                                this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryProcessDetailList", {
                                    parentid: this.Defaultprocesstj,
                                    mommaterial:this.selectlistform.material,
                                    momcomponentgid: this.selectlistform.componentgid,
                                    momlength: this.selectlistform.lengthNum
                                }).then((res) => {
                                    if (res.status == 200) {
                                        if (res.data.status == 200) {
                                            const detailList = res.data.data || [];
                                            if (detailList && detailList.length > 0) {
                                                detailList.forEach((item) => {
                                                    item.momhjmanhour = item.momhjmanhour || 0
                                                    item.momhjmanhour = item.momhjmanhour.toFixed(2)
                                                    const nos = res.data.nos || res.nos || 1
                                                    item.momhjmanhour = Number(item.momhjmanhour) / Number(nos)
                                                    // item.momhjmanhour=Math.ceil(item.momhjmanhour)
                                                })
                                            }
                                            this.Simplifiedprocess_data = detailList
                                        } else {
                                            this.Simplifiedprocess_data = []
                                        }
                                    } else {
                                        this.Simplifiedprocess_data = []
                                    }
                                });
                            }
                        } else {
                            this.Defaultprocessdata = dataList
                            this.Defaultprocess = dataList[0] ? dataList[0].id : ''
                            this.Defaultprocessdata_change()  //查询筒身数据
                        }
                    } else {
                        if (e == 0) {
                            this.Defaultprocessdatatj = []
                        } else {
                            this.Defaultprocessdata = []
                        }
                    }
                } else {
                    if (e == 0) {
                        this.Defaultprocessdatatj = []
                    } else {
                        this.Defaultprocessdata = []
                    }
                }
            });
        },
        // 获取所有工序列表  手动新增的时候需要
        get_queryStandardProcessList() {
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryStandardProcessList", {}).then((res) => {
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        this.queryStandardProcessList = res.data.data || []
                    } else {
                        this.queryStandardProcessList = []
                    }
                } else {
                    this.queryStandardProcessList = []
                }
            });
        },
    // 根据当前登录人查询车间信息
    getDefaultCJInfo() {
      this.$http
        .get(
          "/api/dgmompt/dgmomgl/v1.0/partsOutbound/partsOutboundService/getDefaultCJInfo"
        )
        .then((res) => {
            // console.log('根据当前登录人查询车间信息',res);return
          if (res.status == 200) {
            if (res.data.status == 200) {
              if (res.data.data && res.data.data.length > 0) {
                // this.Basicinformation.shopId = res.data.data[0].id || "";
                //  this.Basicinformation.shopId ="27c506db-db09-4e6d-a44e-02eaa9eb41e6";
                this.momFactoryShortName =res.data.data[0].id=='afcd26b9-4103-485f-8c31-12ea8964feed'?"容器二分厂":"联箱车间"
                //   res.data.data[0].momFactoryShortName || "";
              } else {
                this.$message({
                  type: "error",
                  message: "暂无查询到相关车间信息，请先配置人员辅助信息",
                });
              }
            } else {
              this.$message({
                type: "error",
                message: res.data.info || "接口执行失败！" + res.data.code,
              });
            }
          }
        });
    },
        // 获取上一页的数据 
        get_list_data() {
            this.getDefaultCJInfo()
            this.momnotes = '说明:拼接Do=xx，工作压力xxxMPa，水压试验压力xxxMPa'
            this.selectlistform.momcodenumber = ''
            this.queryCodeNumberList = []
            this.momcodenumbername = ''
            this.datatime = util.datachange2();   //日期默认当天
            let arr = window.localStorage.getItem("selectlist");
            let selectlist = JSON.parse(arr);
            this.selectlistform = selectlist[0]
            // 零件名称分割
            let compname2 = selectlist[0].compname.split(']')
            if (selectlist[0].compname) {
                this.selectlistform.compname2 = compname2[1]
            }
            this.selectlistform.momcodenumber2 = ''
            this.Mergeid = '',
                this.Mergedrawing = ''
            this.Mergemomcodenumber = ''
            this.get_queryProcessTemplateList(0);
            this.get_queryProcessTemplateList(1);
      
            this.get_queryStandardProcessList();
            this.get_queryCodeNumberList()
            setTimeout(() => {
                this.getMaxCode();  //获取编码
            }, 100);
            this.Operationrecords = [{
                username: this.selectlistform.username,
                shenhe: '',
                czz: '',
                datatime: this.datatime
            }]
            this.leftright()
        },
        // 分段重量
        subsectionweightkeyup() {
            if (!this.subsectionweight) {
                this.$message({ title: '温馨提示', message: '请输入分段重量再回车', type: 'warning' }); return
            }
            if (this.subsectionnummber == 0) {
                this.import_Data[1].title3 = this.subsectionweight
            }
            if (this.subsectionnummber == 1) {
                this.import_Data[1].title4 = this.subsectionweight
            }
            if (this.subsectionnummber == 2) {
                this.import_Data[1].title5 = this.subsectionweight
            }
            if (this.subsectionnummber == 3) {
                this.import_Data[1].title6 = this.subsectionweight
            }
            if (this.subsectionnummber == 4) {
                this.import_Data[1].title7 = this.subsectionweight
            }
            if (this.subsectionnummber == 5) {
                this.import_Data[1].title8 = this.subsectionweight
            }
             if (this.subsectionnummber == 6) {
                this.import_Data[1].title9 = this.subsectionweight
            }
            this.subsectionweight = ''
            let sum = { num1: 0, num2: 0, num3: 0, num4: 0, num5: 0, num6: 0 };
            let import_Data = [this.import_Data[1]]
            for (let obj of import_Data) {
                sum.num1 += Number(obj.title3);
                sum.num2 += Number(obj.title4);
                sum.num3 += Number(obj.title5);
                sum.num4 += Number(obj.title6);
                sum.num5 += Number(obj.title7);
                sum.num6 += Number(obj.title8);
            }
            if (this.subsectiondata.length == 1) {
                this.subsectionnummber == ''
            } else {
                if (this.gp_tableHand.length - 3 != this.subsectionnummber) {
                    this.subsectionnummber = this.subsectionnummber + 1
                } else {
                    this.subsectionnummber = 0
                }
            }
            let numbers = 0
            let keys = Object.keys(sum);
            for (let key of keys) {
                if (Number.isNaN(sum[key]) == false) {
                    numbers += Number(sum[key])
                }
            }
            this.import_Data[1].title2 = numbers.toFixed(2)
        },
        // 分段长度回车事件
        subsectionlengthkeyup() {
            if (!this.subsectionlength) {
                this.$message({ title: '温馨提示', message: '请输入分段长度再回车', type: 'error' }); return
            }
            if (Number(this.subsectionlength) > Number(this.Totallength)) {
                this.$message({ title: '温馨提示', message: '分段数量不能大于总长度', type: 'error' }); return
            }

            if (this.subsectionnummber == 0) {
                this.import_Data[0].title3 = this.subsectionlength
            }
            if (this.subsectionnummber == 1) {
                this.import_Data[0].title4 = this.subsectionlength
            }
            if (this.subsectionnummber == 2) {
                this.import_Data[0].title5 = this.subsectionlength
            }
            if (this.subsectionnummber == 3) {
                this.import_Data[0].title6 = this.subsectionlength
            }
            if (this.subsectionnummber == 4) {
                this.import_Data[0].title7 = this.subsectionlength
            }
            if (this.subsectionnummber == 5) {
                this.import_Data[0].title8 = this.subsectionlength
            }
              if (this.subsectionnummber == 6) {
                this.import_Data[0].title9 = this.subsectionlength
            }
            // console.log(this.subsectionnummber,this.import_Data)
            let [arrlist, totalnumber, countnum] = [[], 0, 0]
            for (let key in this.import_Data[0]) {
                if (this.import_Data[0].hasOwnProperty(key) && key != 'title1' && key != 'title2') {
                    arrlist.push(this.import_Data[0][key])
                }
            }
            for (let index = 0; index < arrlist.length; index++) {
                totalnumber += Number(arrlist[index])
            }
            if (Number(totalnumber) > this.import_Data[0].title2) {
                countnum = Number(totalnumber) - this.import_Data[0].title2
                this.$notify({ title: '温馨提示', message: '分段数量的总和：' + totalnumber + ',超出总长度：' + countnum + '请重新编辑！', type: 'error' }); return
            }
            this.subsectionlength = ''
            if (this.subsectiondata.length == 1) {
                this.subsectionnummber == ''
            } else {
                if (this.gp_tableHand.length - 3 != this.subsectionnummber) {
                    this.subsectionnummber = this.subsectionnummber + 1
                } else {
                    this.subsectionnummber = 0
                    this.$nextTick((_) => {
                        this.$refs.autoFocusweight.focus();
                    })
                }
            }
        },

        // 总长回车事件
        Totallengthkeyup() {
            if (!this.Totallength) {
                this.$message({ title: '温馨提示', message: '请输入总长再回车', type: 'warning' }); return
            }
            this.import_Data[0].title2 = this.Totallength
            this.$nextTick((_) => {
                this.$refs.autoFocus.focus();
            })
        },
        tableHeaderColor({ row, column, rowIndex, columnIndex }) {
            if (rowIndex === 0) {
                return "color:rgba(0, 0, 0, .65);height:35px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
            }
        },
        // 左右端控制
        leftright() {
            if (this.circumferential_number == 1) {
                this.rightend = ''
                this.rightenddisabled = true
                this.leftenddisabled = false
            } else if (this.circumferential_number == 2) {
                this.leftend = ''
                this.leftenddisabled = true
                this.rightenddisabled = false
            } else if (this.circumferential_number == 3) {
                this.leftenddisabled = false
                this.rightenddisabled = false
            } else {
                this.leftend = ''
                this.rightend = ''
                this.leftenddisabled = true
                this.rightenddisabled = true
            }
        },
        // 端部环缝选择
        circumferential_numberchange(e) {
            let MaxCode=this.MaxCode
            let MaxCodeList=[]
            if (e == 3) {
                if (this.weldingseam.length <= this.Schematicdata.length) {
                    this.weldingseam.push({ name: Number('H'+this.weldingseam.length + 1)  })
                    this.seamremarksList.push('')
                }
                let arr=[]
                let Splicingsegments_number=this.Splicingsegments_number+1
                    for (let index = 0; index < Splicingsegments_number; index++) {
                            arr.push('工艺焊缝')
                            MaxCodeList.push(MaxCode++)
                    }
                this.MaxCodeList=MaxCodeList
                this.weldseamtypeList=arr
            } else {
                if (this.weldingseam.length > this.Schematicdata.length) {
                    this.weldingseam.splice(this.weldingseam.length - 1, 1)
                    this.seamremarksList.splice(this.weldingseam.length - 1, 1)
                    this.seamremarksnumber = 0
                    this.seamremarks = ''
                }
                if(e==1||e==2){
                    let arr=[]
                    for (let index = 0; index < this.Splicingsegments_number; index++) {
                            arr.push('工艺焊缝')
                            MaxCodeList.push(MaxCode++)
                    }
                    this.MaxCodeList=MaxCodeList
                    this.weldseamtypeList=arr
                }
                if (e == 4) {
                    let arr=[]
                   let Splicingsegments_number=this.Splicingsegments_number-1
                    for (let index = 0; index < Splicingsegments_number; index++) {
                            arr.push('工艺焊缝')
                            MaxCodeList.push(MaxCode++)
                    }
                    this.MaxCodeList=MaxCodeList
                this.weldseamtypeList=arr
                }
               
            }
            this.$forceUpdate()
            this.leftright()
        },
        // 拼接段数选择
        Splicingsegments_numberchange(e) {
            let [numlist, arrlist, arr, gp_tableHand, Schematicdata, import_Data, seamremarksList, weldingseam] = [[100, 50, 33.33, 25, 20, 16.66, 16.66], [], ['A', 'B', 'C', 'D', 'E', 'F','G'], [
                {
                    lm: '集箱编号',
                    zd: 'title1'
                }, {
                    lm: 'L',
                    zd: 'title2'
                }
            ], [], [], [], []]
            let MaxCodeList = []
            let weldseamtypeList = []
            let MaxCode = this.MaxCode
            let shelltypeList = []
            for (let index = 0; index < e; index++) {
                MaxCodeList.push(MaxCode++)
                arrlist.push({ name: arr[index] })
                seamremarksList.push('')
                weldingseam.push({ name: 'H'+Number(index + 1)  })
                shelltypeList.push('筒节')
                weldseamtypeList.push('工艺焊缝')
            }
            this.weldseamtypeList = weldseamtypeList
            this.shelltypeList = shelltypeList
            this.circumferential_number = 1
            this.weldingseam = weldingseam
            this.seamremarksList = seamremarksList
            this.seamremarksnumber = 0 //焊缝备注选择的下标
            this.seamremarks = '' //焊缝备注输入字段
            this.Schematicdata = arrlist
            this.Schematicdata_right = arrlist
            this.circumferential_width = numlist[e - 1]
            this.Schematicdata.forEach((element, index) => {
                Schematicdata.push({
                    lm: element.name,
                    zd: 'title' + Number(index + 3)
                })
            });
            gp_tableHand = gp_tableHand.concat(Schematicdata)
            this.gp_tableHand = gp_tableHand
            this.gp_tableHand.forEach((item, index) => {
                let data = {}
                for (let i = 0; i < this.gp_tableHand.length; i++) {
                    data['title' + Number(i + 1)] = ''
                }
                if (index < 2) {
                    import_Data.push(data)
                }
            })
            import_Data.forEach((item, index) => {
                if (index == 0) {
                    item.title1 = '-'
                }
                if (index == 1) {
                    item.title1 = '重量(吨)'
                }
            })
            this.import_Data = import_Data
            this.import_Data[0].title2 = this.Totallength
            this.subsectionnummber = 0
            if (this.selectlistform.layoutstatus == 0) {
                this.MaxCodeList = MaxCodeList
                this.Splicingdata.forEach((item) => {
                    // let nums = e == 0 ? 0 : e
                    // if (this.nos > 1) {
                    //     item.momhjmanhour = Number(item.momhjmanhour2) / (this.nos - 1)
                    // } else {
                    //     // item.momhjmanhour = (Number(item.momhjmanhour2) / (this.nos))
                    //     // console.log(Number(item.momhjmanhour2),this.nos)
                    // }
                    // if(item.momprocesscode=='5.1.030'||item.momprocesscode=='J212990601'){
                    //     item.momhjmanhour=240*Number(this.Splicingsegments_number-1)
                    // }else{
                    //     item.momhjmanhour=item.momhjmanhour*Number(this.Splicingsegments_number-1)
                    // }
                    // item.momhjmanhour = item.momhjmanhour * Number(this.Splicingsegments_number - 1)
                    // item.momhjmanhour = item.momhjmanhour.toFixed(2)
                    // item.momhjmanhour = Math.ceil(item.momhjmanhour)
                })
            } else {
                // this.Splicingdata.forEach((item) => {
                //     item.momhjmanhour = item.momhjmanhour || 0
                //     item.momhjmanhour = item.momhjmanhour.toFixed(2)
                //     item.momhjmanhour = Math.ceil(item.momhjmanhour)
                // })
            }

        },
        // 编制弹窗
        Benddataworkout_close() {
            this.Simplifiedbodyworkout = false
            this.colsedata()
        },
        Benddataworkout_submit() {
            if (!this.Totallength) {
                this.$message({ title: '温馨提示', message: '请输入总长度', type: 'error' }); return
            }
            // 封装提交参数
            let [import_Data, arrlist, detailList, Splicingdata, Splicingdata2, title2, countnum] = [[this.import_Data[0]], [], [], [], [], '', 0]
            // 封装拼法数据
            for (let obj of import_Data) {
                for (let key in obj) {
                    if (key == 'title2') {
                        title2 = obj[key]
                    }
                    if (obj.hasOwnProperty(key) && key != 'title1' && key != 'title2') {

                        arrlist.push(obj[key])
                    }
                }
            }
            let MomWeightlist = []
            for (let obj of [this.import_Data[1]]) {
                for (let key in obj) {
                    if (key == 'title2') {
                        title2 = obj[key]
                    }
                    if (obj.hasOwnProperty(key) && key != 'title1' && key != 'title2') {
                        MomWeightlist.push(obj[key])
                    }
                }
            }
            // seamremarksList
            arrlist.forEach((item, index) => {
                detailList.push({
                    "momtjtype":this.shelltypeList[index],
                    'momlength': item,  //管段长度
                    'mommaterial': this.selectlistform.mommaterial, //材质
                    'momusenumber': this.selectlistform.qty,  //使用原料数量
                    "MomWeight": MomWeightlist[index] //每一段的重量
                })
            })
            if (!this.selectlistform.momcodenumber) {
                    this.$message.error({ title: '温馨提示', message: '请选择集箱编号！' }); return
             }
            if (this.selectlistform.layoutstatus == 0) {
                if (this.isMergecutting == '1' && !this.Mergeid) {
                    this.$message.error({ title: '温馨提示', message: '请点击合并下料按钮选择数据!' }); return
                }
                if (this.isMergecutting == '1' && !this.selectlistform.momcodenumber2) {
                    this.$message.error({ title: '温馨提示', message: '请选择合并下料的集箱编号！' }); return
                }
            }
             
            let totalnumber = 0
            for (let index = 0; index < arrlist.length; index++) {
                if (!arrlist[index]) {
                    this.$message.error({ title: '温馨提示', message: '请填写拼法的分段长度' }); return
                }
                totalnumber += Number(arrlist[index])
            }
            totalnumber=totalnumber.toFixed(2)
            if (Number(totalnumber) < Number(this.Totallength)) {
                let chanum = this.Totallength - totalnumber
                this.$message({ title: '温馨提示', message: '分段数量的总和不能小于总长度，相差' + chanum + '请重新编辑分段长度', type: 'error' }); return
            }
            if (Number(totalnumber) > this.import_Data[0].title2) {
                countnum = Number(totalnumber) - this.import_Data[0].title2
                this.$notify({ title: '温馨提示', message: '分段数量的总和：' + totalnumber + ',超出总长度：' + countnum + '请重新编辑！', type: 'error' }); return
            }
            if (!this.datatime) {
                this.$message({ title: '温馨提示', message: '请选择日期', type: 'error' }); return
            }
            for (let index = 0; index < this.Simplifiedprocess_data.length; index++) {
                if (this.selectlistform.layoutstatus == 1) {
                    if (this.Simplifiedprocess_data[index].momhjmanhour === "") {
                        this.$message.error({ title: '温馨提示', message: '请输入筒节工序列表的第' + Number(index + 1) + '行的工时' }); return
                    }
                    if (this.Simplifiedprocess_data[index].momhjmanhour < 0) {

                        this.$message.error({ title: '温馨提示', message: '筒节工序列表的第' + Number(index + 1) + '行的工时不能小于0' }); return
                    }
                }
            }
            for (let index = 0; index < this.Splicingdata.length; index++) {
                if (this.Splicingdata[index].momhjmanhour === "") {
                    this.$message.error({ title: '温馨提示', message: '请输入筒身拼接工序列表的第' + Number(index + 1) + '行的工时' }); return
                }
                if (this.Splicingdata[index].momhjmanhour < 0) {
                    this.$message.error({ title: '温馨提示', message: '筒身拼接工序列表的第' + Number(index + 1) + '行的工时不能小于0' }); return
                }
            }
            // if (this.checked == false && !this.Defaultprocess) {
            //     this.$message({ title: '温馨提示', message: '请选择工序模版', type: 'error' }); return
            // }
            //获取缓存里的主列表排料主表id    
            let arrselectData = window.localStorage.getItem("selectData");
            let selectData = JSON.parse(arrselectData);
            this.pljlbid = selectData[0].id
            let datas = {}
            // 0排料 1审批
            if (this.selectlistform.layoutstatus == 0) {
                datas = {
                    layoutDetail: {

                        "leftend": this.seamremarksList.join(','),
                        "rightend": this.rightend,
                        "momnotes": this.momnotes,
                        "drawworker": this.selectlistform.username,//绘制人
                        "drawtime": this.datatime,   //绘制时间
                        "momproductionorderid": this.selectlistform.id,  //零件分批订单id
                        "momproductionorderid1": this.Mergeid,  //合并下料零件分批订单id
                        "mompljlbid": window.localStorage.getItem("ljpid") || selectData[0].id,  //排料主表id
                        "momcuttingsize": this.selectlistform.lengthNum, //长度（lengthNum）
                        "mommaterialquality": this.selectlistform.material,  //材质（material）
                        "mompartname": this.selectlistform.compname,  //零件名称compname
                        "momdemandquantity": this.selectlistform.qty,  //需求数量（qty）
                        "momblankinglength": this.selectlistform.lengthNum, //落料长度（lengthNum）
                        "momjobnumber": this.selectlistform.momjobnumber,  //工号(momjobnumber)
                        "momcomponentdrawingno": this.selectlistform.mompartdrawingnumber,   //部件图号(drawing)
                        "momoutsidediameter": this.selectlistform.outDiameter,   //外径(outDiameter )
                        "momwallthickness": this.selectlistform.wallThickness,   //壁厚(outDiameter )
                        "mompartsdrawingnumber": this.selectlistform.drawing,  //零件图号
                        "mommaterialclasses": this.selectlistform.ljlb  //零件类别（ljlb）
                    },
             
                    spelling: {
                        'momnotes':this.seamremarksList,
                        'momtypes':this.weldseamtypeList.join(','),
                        'MomMarker': this.imgUrl,  //生成的排料图
                        "codes": this.MaxCodeList.join(","),
                        "MomTotalWeight": this.import_Data[1].title2, //总重量
                        "momdbhh": this.circumferential_number,  //端部环缝
                        "momcomponentdrawingno": this.selectlistform.drawing,   //零件图号(drawing)
                        "momjobnumber": this.selectlistform.momjobnumber,  //工号(momjobnumber)
                        "mompartdrawingname": this.selectlistform.mompartdrawingname,  //部件名称（mompartdrawingname）
                        "mompartdrawingno": this.selectlistform.mompartdrawingnumber,  //部件图号
                        "mompartorderplanid": selectData[0].momproductionorderid,//部件计划id
                        "momrootnumber": this.selectlistform.qty,  //根数（qty）
                        "mommaterial": this.selectlistform.material,  //材质（material）
                        "momblankinglength": this.Totallength,  //零件长度 Totallength
                        "mompljlbid": window.localStorage.getItem("ljpid") || selectData[0].id,  //排料主表id
                        "momcomponentid": this.selectlistform.componentgid,  //零件ID
                        "detailList": detailList,
                        'mombhbzmxid': this.selectlistform.momcodenumber,
                        'mombhbzmxid1': this.selectlistform.momcodenumber2   //合并下料选择的编号ID
                    },
                    tjprocessTemplate: {
                        "id": this.Defaultprocesstj, //标准工序模板id
                        'detailList': this.Simplifiedprocess_data    // 标准工序明细数据
                    },
                    tsprocessTemplate: {
                        // "id": '7c03393d-3cac-45db-b051-0d956a8533d3', //标准工序模板id
                        "id": this.Defaultprocess, //标准工序模板id
                        'detailList': this.Splicingdata    // 标准工序明细数据
                    }
                }
                this.captureDivAsImage(datas)
            } else {
                datas = this.saveTSDataform
                datas.momnotes = this.momnotes,
                    datas.leftend = this.leftend,
                    datas.rightend = this.rightend,
                    datas.tjprocessTemplate.id = this.Defaultprocesstj
                datas.tjprocessTemplate.detailList = this.Simplifiedprocess_data
                datas.tsprocessTemplate.id = this.Defaultprocess
                datas.tsprocessTemplate.detailList = this.Splicingdata
                this.submit_data_change(datas)
            }

        },
        // 提交数据方法
        submit_data_change(datas) {
            if (this.selectlistform.layoutstatus == 0) {
                // 接口排料图传参字段赋值
                datas.spelling.mommarker = this.imgUrl
            }
            const loading = this.$loading({
                lock: true,
                text: "提交中...",
                spinner: "el-icon-loading",
            });
            let url = this.selectlistform.layoutstatus == '0' ? 'saveBarrelDischarge' : 'saveTSData'
            this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/" + url, datas).then((res) => {
                loading.close();
                if (res.status == 200) {
                    if (res.data.status == 200) {
                        this.$message({ title: '成功', message: res.data.message || '数据提交成功！', type: 'success' });
                        if (this.selectlistform.layoutstatus == '0') {
                            // this.toGetPdf(true, true);
                            this.colsedata()
                            this.$emit("Simplifiedbodyworkoutsucces", this.selectlistform.layoutstatus);
                        } else {
                            this.colsedata()
                            this.$emit("Simplifiedbodyworkoutsucces", this.selectlistform.layoutstatus);
                        }
                    } else {
                        this.loading = false
                        this.$message({ title: '失败', message: res.data.message || res.data.info || '提交失败！', type: 'error' }); return
                    }
                } else {
                    this.loading = false
                    this.$message({ title: '失败', message: res.info||'提交失败'+res.status, type: 'error' }); return
                }
            });
        },
        // 上传弹窗
        Benddata_close() {
            this.Simplifiedbody = false
            this.Simplifiedbodyworkout = false
        },
        Benddata_submit() {
            this.Simplifiedbodyworkout = true
        },
        // 清空数据
        colsedata() {
            let that = this
            that.weldseamtypeList = ['工艺焊缝'] //焊缝类型 工艺焊缝，设计焊缝     
            that.shelltypeList = ['筒节'] //筒节类别：筒节，三通，弯头，过渡管
            this.imgUrl = ''  //清空排料图
            that.isMergecutting = '0'
            that.weldingseam = [{ name: '1H' }]
            that.seamremarksnumber = 0  //焊缝备注选择的下标
            that.seamremarks = ''  //焊缝备注输入字段
            that.seamremarksList = ['']   //焊缝存储字段
            that.leftend = ''
            that.leftenddisabled = false
            that.rightend = ''
            that.rightenddisabled = false
            that.momnotes = ''
            that.Defaultprocess = ''
            that.Defaultprocessdata = []
            that.Defaultprocesstj = ''
            that.Defaultprocessdatatj = []
            that.circumferential_width = 100
            that.subsectionnummber = 0
            that.checked = false
            that.Defaultprocess = ''
            that.Splicingsegments_number = 1
            that.circumferential_number = 1
            that.Schematicdata = [{ name: 'A' }],  //示意图数据
                that.Schematicdata_right = [{ name: 'A' }],  //右侧示意图数据
                that.import_Data = [{
                    title1: '-',
                    title2: '',
                    title3: ''
                }, {
                    title1: '重量(吨)',
                    title2: '',
                    title3: ''
                }],
                that.gp_tableHand = [{
                    lm: '集箱编号',
                    zd: 'title1'
                }, {
                    lm: 'L',
                    zd: 'title2'
                }, {
                    lm: 'A',
                    zd: 'title3'
                }]
            that.Totallength = ''
            that.Splicingdata = []
            that.Splicingdat2 = []
            that.Simplifiedbodyworkout = false
        },
        // 上传pdf接口 async 
        async UploadPdf(e) {
            //res拿到base64的pdf
            const loading = this.$loading({
                lock: true,
                text: "PDF文件上传中...",
                spinner: "el-icon-loading",
            });
            let pdfBase64Str = e;
            let title = this.momcodenumbername.split('#')
            let title2 = this.Mergemomcodenumber ? this.Mergemomcodenumber.split('#') : ''
            let pdftitle = ''
            if (this.Mergemomcodenumber) {
                pdftitle = title[0] + '_' + title2[0]
            } else {
                pdftitle = title[0]
            }
            var myfile = this.dataURLtoFile(pdfBase64Str, this.selectlistform.drawing + '(' + pdftitle + ')' + ".pdf"); //调用一下下面的转文件流函数
            const formdata = new FormData();
            formdata.append("files", myfile); // 文件对象
            let that = this
            let res = await fetch("/api/dgmompt/dgmomgl/v1.0/Material/uploadBarrelchart?pljlbid=" + window.localStorage.getItem("ljpid"), {
                method: "post",
                headers: {
                    "Content-Type": "multipart/form-data"
                }, body: formdata
            })
            that.loading = false;
            res.json().then((data) => {
                loading.close();
                that.loading = false
                if (data.status == 200) {
                    that.$message({ message: 'PDF文件上传成功！', type: 'success' });
                    that.colsedata()
                    this.$emit("Simplifiedbodyworkoutsucces", this.selectlistform.layoutstatus);
                } else {
                    this.$notify.error({ title: '错误', message: data.info || '系统错误！' });
                }
            })
        },
        dataURLtoFile(dataurl, filename) {
            var arr = dataurl.split(","),
                mime = arr[0].match(/:(.*?);/)[1],
                bstr = atob(arr[1]),
                n = bstr.length,
                u8arr = new Uint8Array(n);
            while (n--) {
                u8arr[n] = bstr.charCodeAt(n);
            }
            return new File([u8arr], filename, { type: mime });

        },
        toGetPdf(val, download) {
            let that = this
            this.$nextTick(() => {
                // setTimeout(() => {
                window.scrollTo(0, 0);
                let title = util.datachange();
                this.getPdf(title, download).then((res) => {
                    this.UploadPdf(res);
                });
                // }, 500);

            });

        },
        // 下载pdf
        htmlToPdf() {
            this.toGetPdf(true, true);
            const loading = this.$loading({
                lock: true,
                text: "下载中，请稍后",
                spinner: "el-icon-loading",
                background: "rgba(0, 0, 0, 0.7)",
            });
            setTimeout(() => {
                loading.close();
            }, 1000);
        },
        //解析excel
        analysis(file) {
            return new Promise(function (resolve, reject) {
                const reader = new FileReader();
                reader.onload = function (e) {
                    const data = e.target.result;
                    let datajson = read(data, {
                        type: "binary",
                    });
                    const result = [];
                    datajson.SheetNames.forEach((sheetName) => {
                        result.push({
                            sheetName: sheetName,
                            sheet: utils.sheet_to_json(datajson.Sheets[sheetName]),
                        });
                    });
                    resolve(result);
                };
                reader.readAsBinaryString(file.file);
            });
        },
        //导入文件
        getExcelyuancail(file) {
            const types = file.file.name.split(".")[1]; //获取文件后缀
            const fileType = ["xlsx", "xls"].some((item) => item === types);
            if (!fileType) {
                this.fileListyuancail = []; //清空数据
                this.$message("格式错误！请重新选择");
                return;
            }
            this.loading = true
            this.analysis(file).then((tableJson) => {
                if (tableJson && tableJson.length > 0) {
                    //成功解析出数据
                    let dataExcel = tableJson[0];
                    const result = dataExcel.sheet.map((obj) => {
                        return {
                            MomMaterialQuality: obj["材质（必填）"],
                            MomOutsideDiameter: obj["外径（必填）"],
                            MomWallThickness: obj["壁厚（必填）"],
                            MomLength: obj["长度（必填）"],
                            MomRootNumber: obj["数量（必填）"],
                            MomIsUse: obj["是否必用是/否（必填）"],
                            momisextended: obj['是否接长是/否（必填）'],
                            id: "",
                            mompljlbid: ""
                        };
                    });
                    let MomMaterialQuality = result[0].MomMaterialQuality + result[0].MomOutsideDiameter + result[0].MomWallThickness
                    let [MomMaterialQuality2, show] = ['', true]
                    for (let index = 0; index < result.length; index++) {
                        this.loading = false
                        this.fileListyuancail = []; //清空数据
                        MomMaterialQuality2 = result[index].MomMaterialQuality + result[index].MomOutsideDiameter + result[index].MomWallThickness
                        if (MomMaterialQuality != MomMaterialQuality2) {
                            show = false
                            this.fileListyuancail = []; //清空数据
                            this.$message.error("材质或规格不一致，请重新导入！"); return
                        }
                        if (!result[index].MomMaterialQuality) {
                            this.$message.error("表格第" + Number(index + 1) + "行的材质字段为空，请重新编辑后导入！"); return
                        }
                        if (!result[index].MomOutsideDiameter) {
                            this.$message.error("表格第" + Number(index + 1) + "行的外径字段为空，请重新编辑后导入！"); return
                        }
                        if (!result[index].MomWallThickness) {
                            this.$message.error("表格第" + Number(index + 1) + "行的壁厚字段为空，请重新编辑后导入！"); return
                        }
                        if (!result[index].MomLength) {
                            this.$message.error("表格第" + Number(index + 1) + "行的长度字段为空，请重新编辑后导入！"); return
                        }
                        if (!result[index].MomIsUse) {
                            this.$message.error("表格第" + Number(index + 1) + "行的是否必用字段为空，请重新编辑后导入！"); return
                        }
                        if (!result[index].momisextended) {
                            this.$message.error("表格第" + Number(index + 1) + "行的是否接长字段为空，请重新编辑后导入！"); return
                        }
                    }
                    if (show == true) {
                        this.$message.success("数据导入成功！");
                        this.import_Data = result;
                        this.fileListyuancail = []; //清空数据
                    }
                } else {
                    this.fileListyuancail = []; //清空数据
                    this.loading = false
                    this.$message.error("数据导入失败！");
                }
                setTimeout(() => {
                    this.loading = false
                }, 500);
            });
        },
    },
};
</script>

<style scoped>
.weldseamtypeList {
    position: absolute;
    left: -30px;
    top: -60px;
    width: 100px;
}
.weldseamtypeListright{
    position: absolute;
    top: -60px;
    width: 100px;
}

.el-dialog--center .el-dialog__body {
    text-align: initial;
    padding: 1px 25px 30px;
}

.workcenter {
    width: 100%;
    position: absolute;
    top: -14px;
    left: 0%;
    height: 80px;
}

.workout_and_venter_view {
    width: 100px;
    position: relative;
    text-align: center;
}

.workout_and_shuright {
    position: absolute;
    background-color: #000;
    width: 1px;
    height: 15px;
    right: 0%;
    top: 50%;
    transform: translate(-50%, -50%);
}

.workout_and_shu {
    position: absolute;
    background-color: #000;
    width: 2px;
    height: 15px;
    left: 0%;
    top: 50%;
    transform: translate(-50%, -50%);
}

.workout_and_view {
    position: absolute;
    width: 100%;
    border: 1px solid #000;
    margin: auto;
    margin-top: 25px;
    margin-bottom: 20px;

}

.workout_and_view2 {
    position: relative;
    width: 85%;
    margin: auto;
    margin-bottom: 30px;
    margin-top: 20px;
}

.workout_and {
    width: 14%;
    text-align: center;
}

.topelement_num2 {
    position: absolute;
    top: -27px;
    left: 1px;
    text-decoration: underline;
}

.topelement2 {
    width: 15px;
    border-top: 1px solid #cfcbcb;
    transform: rotate(-45deg);
    position: absolute;
    left: -3px;
    top: -6px;
}

.topelement_num {
    position: absolute;
    top: -27px;
    right: -20px;
    text-decoration: underline;
}

.topelement {
    width: 15px;
    border-top: 1px solid #cfcbcb;
    transform: rotate(-45deg);
    position: absolute;
    right: -13px;
    top: -6px;
}

.element {
    width: 15px;
    border-top: 1px solid #cfcbcb;
    transform: rotate(45deg);
    position: absolute;
    right: -7px;
    bottom: 0;
}

.Schematic_center_view>div:nth-child(1) {
    width: 100%;
    height: 35px;
    background-color: #f1efef;
    border-bottom: 1px solid #999;
    position: relative;
}

.Schematic_center_view>div:nth-child(2) {
    width: 100%;
    height: 35px;
    border-bottom: 1px solid #999;
    position: relative;
}

.Schematic_center_view {
    /* width: 20%; */
    border-right: 1px solid #999;
    height: 100px;
    position: relative;
    text-align: center;
}

.Schematic_diagrambottom>div {
    width: 100%;
    border-top: 1px solid #999;
}

.Schematic_diagrambottom {
    width: 100%;
    display: flex;
    align-items: center;
    justify-content: center;
    position: absolute;
    left: 0;
    bottom: 0px;
}

.Schematic_diagram {
    width: 98%;
    height: 120px;
    margin: auto;
    border-top: 1px solid #999;
    border-left: 1px solid #999;
    border-right: 1px solid #999;
    margin-top: 30px;
    position: relative;
    display: flex;
}

.Schematic_diagram_view {
    display: flex;
    justify-content: center;
    height: 170px;
    /* border: 1px solid #f5f4f4; */
    width: 96%;
    margin: auto;
}

.workout_left_headerview1>div>span {
    font-weight: 600
}

.workout_left_headerview1 {
    margin-right: 30px;
    margin-bottom: 15px;
    align-items: center;
}

.workout_left_header {
    display: flex;
    flex-wrap: wrap;
    border-bottom: 1px solid #dfdddd;
}

.workout_left_view {
    width: 59%;
}

.workout_right_view {
    width: 40%;
}
</style>