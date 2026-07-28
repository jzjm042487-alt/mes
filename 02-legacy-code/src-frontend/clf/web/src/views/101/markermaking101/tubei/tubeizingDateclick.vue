<template>
  <div>
    <el-dialog
      title="生产订单选择弹窗"
      :close-on-click-modal="false"
      :visible.sync="visible1"
      width="82%"
      top="4vh"
      :before-close="cancel"
      center
      :show-close="false"
    >
      <div style="height: 480px; overflow: auto">
        <el-form :model="searchFrom" label-width="100px" class="fx fx-warp">
          <div class="searchFrom_header" style="margin-top: 0;">
            <div class="flex">
              <div>
                <span>工号：</span>
                <span v-for="(item, index) in momjobnumbers" :key="index"
                  >{{ item
                  }}<span v-if="index != momjobnumbers.length - 1"
                    >，</span
                  ></span
                >
              </div>
              <div>
                <span>部件图号：</span>
                <span
                  v-for="(item, index) in mompartsdrawingnumbers"
                  :key="index"
                  >{{ item }}
                  <span v-if="index != mompartsdrawingnumbers.length - 1"
                    >，</span
                  ></span
                >
              </div>
            </div>
          </div>
        </el-form>
        <!-- 分组循环数据 -->
        <div v-for="(item, index) in arrlist" :key="index">
          <el-form :model="searchFrom" label-width="100px" class="fx fx-warp">
            <div class="formheader_form" style="padding: 0;">
              <div style="font-size: 17px;font-weight: 500;padding-right: 30px;font-weight: 600;">材质分组{{ index + 1 }}</div>
              <span>材质：{{ item.mommaterial }}</span>
              <span style="padding-left: 20px">规格：{{ item.formdatas[0].specification }}</span>
              <div style="padding-left: 20px">原材料利用率：</div>
                <el-input
                  v-model="item.materialrate"
                  style="width: 100px"
                  placeholder="请输入"
                  clearable
                  type="number"
                  maxlength="7"
                  size="mini"
                ></el-input>
              <div style="padding-left: 20px">最小不可拼长度：</div>
                <!--   oninput="value=value.replace(/[^0-9]/g,'')" -->
                <el-input
                  v-model="item.bkpcd"
                  style="width: 100px"
                  placeholder="请输入"
                  oninput="value=value.replace(/[^\d]|^[0]/g, '')"
                  clearable
                  type="number"
                  maxlength="7"
                  size="mini"
                ></el-input>
              <div style="padding-left: 20px">刀口余量：</div>
                <el-input
                  v-model="item.dkyl"
                  style="width: 100px"
                  placeholder="请输入"
                  oninput="value=value.replace(/[^\d]|^[0]/g, '')"
                  clearable
                  type="number"
                  maxlength="7"
                  size="mini"
                ></el-input>
                <div class="is_show" v-if="displayshow" @click="is_showclick(index)">
                  {{item.is_show?'收起':'展开'}}分组 <span><i :class="item.is_show?'el-icon-arrow-up':'el-icon-arrow-down'"></i></span>
                </div>
                <el-button v-if="displayshow" @click="Material_adjustment(index)">材料调整</el-button>
            </div>
          </el-form>
          <!-- 表格主体 -->
          <div style="padding-top: 10px;border-top: 1px solid #dedada;margin-top: 10px;"></div>
          <div v-if="item.is_show&&displayshow">
            <h5>生产订单</h5>
            <el-table
              :data="item.formdatas"
              :header-cell-style="tableHeaderColor"
              :border="true"
              header-row-class-name="table-title"
              stripe
              height="100%">
              <div>
                <el-table-column
                  type="index"
                  align="center"
                  width="55"
                  label="序号"></el-table-column>
                <el-table-column
                  label="零件图号"
                  align="center"
                  prop="partsdrawingnumber"
                  resizable></el-table-column>
                <el-table-column
                  label="零件名称"
                  align="center"
                  width="270"
                  prop="partsdrawingname"
                  resizable></el-table-column>
                <el-table-column
                  label="需求数量"
                  align="center"
                  prop="qty"
                  resizable
                ></el-table-column>
                <el-table-column
                  label="下料尺寸"
                  align="center"
                  prop="momcuttingsize"
                  resizable
                ></el-table-column>
                <el-table-column label="落料长度" prop="blankinglength" align="center" resizable>
                  <template slot-scope="scope">
                    <el-input
                      placeholder="落料长度"
                      maxlength="7"
                      type="number"
                      v-model="scope.row.blankinglength">
                    </el-input>
                  </template>
                </el-table-column>
                <el-table-column
                  label="最大焊口"
                  align="center"
                  prop="developedlength"
                  resizable
                >
                  <template slot-scope="scope">
                    <el-input
                      placeholder="最大焊口"
                      maxlength="7"
                      type="number"
                      v-model="scope.row.developedlength">
                    </el-input>
                  </template>
                </el-table-column>
                <el-table-column label="不可拼区域" width="200" align="center" prop="unweldablearea" resizable>
                  <template slot-scope="scope">
                    <span>{{ scope.row.unweldablearea||'-' }}</span>
                  </template>
                </el-table-column>
              </div>
            </el-table>
            <!-- 原材料库存 -->
            <div class="flex" style="padding: 10px 0; align-items: center">
              <div>原材料库存</div>
              <span style="padding-left: 20px">材质：{{ item.mommaterial }}</span>
              <span style="padding-left: 20px"
                >规格：{{ item.specification }}
              </span>
            </div>
            <div style="width: 50%; padding-bottom: 20px">
              <el-table
              :header-cell-style="tableHeaderColor"
                :data="item.Stock"
                :border="true"
                stripe
                height="200px"
              >
                <el-table-column
                  type="index"
                  fixed="left"
                  width="55"
                  align="center"
                  label="序号"
                ></el-table-column>
                <el-table-column
                  label="长度"
                  align="center"
                  prop="stock_length"
                  resizable
                ></el-table-column>
                <el-table-column
                  label="数量"
                  prop="stock_demand"
                  align="center"
                  resizable
                ></el-table-column>
                <el-table-column label="是否必用"  align="center" prop="Is_Must" resizable>
                </el-table-column>
                <!-- <el-table-column label="是否接长"  align="center" prop="momisextended" resizable>
                </el-table-column> -->
              </el-table>
            </div>
        </div>

        </div>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button @click="cancel">取消</el-button>
        <el-button type="primary" v-if="!displayshow" class="btncorlor" @click="save(1)">下一步</el-button>
        <el-button type="primary" v-else class="btncorlor" @click="save(2)">预览</el-button>
      </span>
    </el-dialog>
      <!-- 102导入原材料数据弹窗 -->
      <el-dialog
      :title="import_popuptitle"
      :visible.sync="import_popup"
      width="75%"
      center
      :close-on-click-modal="false"
      :show-close="false"
      top="4vh"
    >
      <el-form  label-width="100px" class="fx fx-warp">
        <div class="searchFrom_header" >
          <div class="flex" style="font-size: 14px;">
            <div> 
              <span>工号：</span>
              <span v-for="(item, index) in momjobnumbers" :key="index">{{ item}}<span v-if="index != momjobnumbers.length - 1">,</span></span
              >
            </div>
            <div>
              <span>部件图号：</span>
              <span v-for="(item, index) in mompartsdrawingnumbers" :key="index"
                >{{ item }}
                <span v-if="index != mompartsdrawingnumbers.length - 1">,</span></span>
            </div>
          </div>
          <div>
            <el-form-item>
              <div
                class="flex"
                style=" align-items: center; justify-content: space-between;">
                <!-- <el-button class="btn  ">更新</el-button> -->
                <div style="margin: 0 10px">
                  <el-upload
                    action
                    :limit="1"
                    :show-file-list="false"
                    :http-request="getExcelyuancail2"
                    :file-list="fileListyuancail2">
                    <el-button size="small" :disabled="loading">点击上传</el-button>
                  </el-upload>
                </div>
                <el-button size="small" :disabled="loading" @click="import_Datadownload">模板下载 </el-button>
              </div>
            </el-form-item>
          </div>
        </div>
      </el-form>
      <el-tabs v-model="activeName" type="card" >
        <el-tab-pane
          v-for="(item, index) in eltabList"
          :key="index"
          :label="item.lable"
          :name="item.name"> 
          <div
            v-if="activeName == 1"
            v-loading="loading"
            element-loading-text="加载中..."
            style="padding-bottom: 20px">
            <el-table
              :data="import_Data"
              height="47vh"
              :border="true"
              :header-cell-style="tableHeaderColor"
              ref="IMPORT"
              header-row-class-name="table-title"
              stripe
              @row-click="handleRowClick_import"
              @selection-change="(e) => handleSelectionChange_import(e)"
            >
              <el-table-column type="selection" align="center" width="45"></el-table-column>
              <el-table-column
                type="index"
                width="55"
                align="center"
                label="序号"
              ></el-table-column>
              <el-table-column
                label="材质"
                align="center"
                prop="momMaterialQuality"
                resizable
              ></el-table-column>
              <el-table-column
                label="外径"
                align="center"
                prop="momOutsideDiameter"
                resizable
              ></el-table-column>
              <el-table-column
                label="壁厚"
                align="center"
                prop="momWallThickness"
                resizable
              ></el-table-column>
              <el-table-column
                label="长度"
                align="center"
                prop="momLength"
                resizable
              ></el-table-column>
              <el-table-column
                label="数量"
                align="center"
                prop="momRootNumber"
                resizable
              ></el-table-column>
              <el-table-column label="是否必用"  align="center" prop="momIsUse" resizable>
                <template slot-scope="scope">
                  <el-select v-model="scope.row.momIsUse" placeholder="请选择">
                    <el-option
                      v-for="item in isoptions"
                      :key="item.value"
                      :label="item.label"
                      :value="item.value"
                    >
                    </el-option>
                  </el-select>
                </template>
              </el-table-column>
              <el-table-column
                label="真实材质"
                align="center"
                prop="momRealMaterialQuality"
                resizable
              ></el-table-column>
              <el-table-column
                label="真实规格"
                align="center"
                prop="momRealSpecifications"
                resizable
              ></el-table-column>
              <el-table-column label="是否代用"  align="center" prop="momIsSubstitute" resizable>
                <template slot-scope="scope">
                    <span>{{ scope.row.momIsSubstitute=='0'?'否':'是' }}</span>
                </template>
              </el-table-column>
            </el-table>
          </div>
          <div
            v-if="activeName == 2"
            >
            <VTable
              :isBorder="true"
              :loading="loading"
              :columns="Quotaverification_columns"
              height="47vh"
              :isIndex="false"
              :styleBack="styleBacks"
              :table-data="Quotaverification">
              <template slot="index" slot-scope="{ row }">
                <span v-if="row.momisextended == '否'">{{row.index}}</span>
                <span v-if="row.momisextended == '是'" style="color: red;">{{row.index}}</span>
              </template>
              <template slot="momMaterialQuality" slot-scope="{ row }">
                <span v-if="row.momisextended == '否'">{{row.momMaterialQuality}}</span>
                <span v-if="row.momisextended == '是'" style="color: red;">{{row.momMaterialQuality}}</span>
              </template>
              <template slot="momOutsideDiameter" slot-scope="{ row }">
                <span v-if="row.momisextended == '否'">{{row.momOutsideDiameter}}</span>
                <span v-if="row.momisextended == '是'" style="color: red;">{{row.momOutsideDiameter}}</span>
              </template>
              <template slot="momWallThickness" slot-scope="{ row }">
                <span v-if="row.momisextended == '否'">{{row.momWallThickness}}</span>
                <span v-if="row.momisextended == '是'" style="color: red;">{{row.momWallThickness}}</span>
              </template>
              <template slot="momquota2" slot-scope="{ row }">
                <span v-if="row.momisextended == '否'">{{row.momquota2||'-'}}</span>
                <span v-if="row.momisextended == '是'" style="color: red;">{{row.momquota2||'-'}}</span>
              </template>
              <template slot="momLength" slot-scope="{ row }">
                <span v-if="row.momisextended == '否'">{{row.momLength}}</span>
                <span v-if="row.momisextended == '是'" style="color: red;">{{row.momLength}}</span>
              </template>
              <!-- ratio  百分比 -->
              <template slot="ratio" slot-scope="{ row }">
                <span v-if="row.momisextended == '否'">{{row.ratio||'0'}}</span>
                <span v-if="row.momisextended == '是'" style="color: red;">{{row.ratio||'0'}}</span>
              </template>
              <template slot="momisextended" slot-scope="{ row }">
                <span v-if="row.momisextended == '否'">{{row.momisextended}}</span>
                <span v-if="row.momisextended == '是'" style="color: red;">{{row.momisextended}}</span>
              </template>
            </VTable>
          </div>
        </el-tab-pane>
      </el-tabs>
      <span slot="footer" class="dialog-footer">
        <el-button :disabled="loading" @click="selectYCLDataclick_close">取 消</el-button>
        <el-button :disabled="loading" type="primary" @click="selectYCLDataclick">确 定</el-button>
      </span>
    </el-dialog>
    <!-- 预览弹窗 -->
    <el-dialog
      title="生产订单-预览"
      :close-on-click-modal="false"
      :visible.sync="Preview"
      width="80%"
      center
      top="4vh"
      :show-close="false"
    >
   
      <div style="height: 480px; overflow: auto">
        <!-- 分组循环数据 -->
        <div v-for="(item, index) in arrlist" :key="index">
          <el-form :model="searchFrom" label-width="100px" class="fx fx-warp">
            <div class="formheader_form" style="padding: 10px 0;">
              <div style="font-size: 17px;font-weight: 500;padding-right: 30px;">材质分组{{ index + 1 }}</div>
              <span>材质：{{ item.mommaterial }}</span>
              <span style="padding-left: 20px"
                >规格：{{ item.formdatas[0].specification }}</span
              >
              <div style="padding-left: 20px">原材料利用率：</div>
              <div>{{ item.materialrate || "-" }}</div>
              <div style="padding-left: 20px">最小不可拼长度：</div>
              <div>{{ item.bkpcd || "-" }}</div>
              <div style="padding-left: 20px">刀口余量：</div>
              <div>{{ item.dkyl || "-" }}</div>
              <div  class="is_show" v-if="displayshow" @click="is_showclick(index)">
                  {{item.is_show?'收起':'展开'}}分组 <span><i :class="item.is_show?'el-icon-arrow-up':'el-icon-arrow-down'"></i></span>
                </div>
            </div>
            <div class="searchFrom_header" v-if="item.is_show&&displayshow">
            <div class="flex" style="justify-content: space-between;width: 100%;">
              <div class="flex">
                <div>
                <span>工号：</span>
                <span v-for="(item, index) in momjobnumbers" :key="index"
                  >{{ item
                  }}<span v-if="index != momjobnumbers.length - 1"
                    >，</span
                  ></span
                >
              </div>
              <div>
                <span>部件图号：</span>
                <span
                  v-for="(item, index) in mompartsdrawingnumbers"
                  :key="index"
                  >{{ item }}
                  <span v-if="index != mompartsdrawingnumbers.length - 1"
                    >，</span
                  ></span
                >
              </div>
              </div>
              <!-- <el-button type="primary" size="mini" class="btncorlor" :disabled="downloadjsonshow" @click="downloadjson">下载JSON文件</el-button > -->
            </div>
            <div></div>
           </div>
          </el-form>
          <!-- 表格主体 -->
          <div v-if="item.is_show&&displayshow">
          <h5>生产订单</h5>
          <el-table
            :data="item.formdatas"
            :border="true"
            :header-cell-style="tableHeaderColor"
            header-row-class-name="table-title"
            stripe
            height="100%"
          >
            <div>
              <el-table-column
                type="index"
                fixed="left"
                width="55"
                align="center"
                label="序号"
              ></el-table-column>
              <el-table-column
                label="零件图号"
                align="center"
                prop="partsdrawingnumber"
                resizable
              ></el-table-column>
              <el-table-column
                label="零件名称"
                align="center"
                width="270"
                prop="partsdrawingname"
                resizable
              ></el-table-column>
              <el-table-column
                label="需求数量"
                align="center"
                prop="qty"
                resizable
              ></el-table-column>
              <el-table-column
                label="下料尺寸"
                align="center"
                prop="momcuttingsize"
                resizable
              ></el-table-column>
              <el-table-column label="落料长度" align="center" prop="blankinglength" resizable>
                <template slot-scope="scope">
                  <el-input
                    placeholder="落料长度"
                    :disabled="disabled"
                    maxlength="7"
                    type="text"
                    v-model="scope.row.blankinglength"
                  >
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column
                label="最大焊口"
                align="center"
                prop="developedlength"
                resizable
              >
                <template slot-scope="scope">
                  <el-input
                    placeholder="最大焊口"
                    :disabled="disabled"
                    maxlength="7"
                    type="text"
                    v-model="scope.row.developedlength"
                  >
                  </el-input>
                </template>
              </el-table-column>
              <el-table-column
                label="不可拼区域"
                align="center"
                prop="developedlength"
                resizable
              >
                <template slot-scope="scope">
                  <el-input
                    placeholder="不可拼区域"
                    :disabled="disabled"
                    maxlength="7"
                    type="text"
                    v-model="scope.row.unweldablearea"
                  >
                  </el-input>
                </template>
              </el-table-column>
            </div>
          </el-table>
          <!-- 原材料库存 -->
          <div class="flex" style="padding: 10px 0; align-items: center;">
            <div>原材料库存</div>
            <span style="padding-left: 20px">材质：{{ item.mommaterial }}</span>
            <span style="padding-left: 20px"
              >规格：{{ item.specification }}
            </span>
          </div>
          <div style=" width: 50%;padding-bottom: 20px">
            <el-table
              :data="item.Stock"
              :header-cell-style="tableHeaderColor"
              :border="true"
              header-row-class-name="table-title"
              height="200px"
            >
              <el-table-column
                type="index"
                align="center"
                width="55"
                label="序号"
              ></el-table-column>
              <el-table-column
                label="长度"
                align="center"
                prop="stock_length"
                resizable
              ></el-table-column>
              <el-table-column
              align="center"
                label="数量"
                prop="stock_demand"
                resizable
              ></el-table-column>
              <el-table-column label="是否必用"  align="center" prop="Is_Must" resizable>
              </el-table-column>
              <!-- <el-table-column label="是否接长管"  align="center" prop="momisextended" resizable>
              </el-table-column> -->
            </el-table>
          </div>
        </div>

        </div>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button @click="Preview = false" :disabled="Previewdisabled">取消</el-button>
        <el-button type="primary" class="btncorlor" :disabled="Previewdisabled" @click="toNestingInterface">确 定</el-button>
      </span>
    </el-dialog>
    <!-- 排料过程-弹窗 -->
    <el-dialog
      title="排料过程-弹窗"
      :visible.sync="Discharging_process"
      width="40%"
      :close-on-click-modal="false"
      center
      :show-close="false"
    >
      <div class="modal_view">
        <div style="width: 100%; color: red">
          提示：当前排料软件正在执行排料计算···
        </div>
        <div style="width: 50%">
          工号:
          <span v-for="(item, index) in momjobnumbers" :key="index"
            >{{ item
            }}<span v-if="index != momjobnumbers.length - 1">、</span></span
          >
        </div>
        <div style="width: 50%">
          部件图号:
          <span v-for="(item, index) in mompartsdrawingnumbers" :key="index"
            >{{ item }}
            <span v-if="index != mompartsdrawingnumbers.length - 1"
              >、</span
            ></span
          >
        </div>
        <div style="width: 100%">
          排料进度:{{get_purecut_result ===false ? "已接收、排料中" : "已接收、已完成"}}
        </div>
      </div>
      <span slot="footer">
        <el-button type="primary" size="small" @click="confirmprocess">确定</el-button>
      </span>
    </el-dialog>
    <!-- 问题列表 -->
    <el-dialog title="问题分解" top="4vh" :visible.sync="problem_show" width="90%"   :before-close="cancellationclose" :close-on-click-modal="false"
      :show-close="true" center>
      <div class="flex" style="position: absolute;top: 52px;left: 20px;" >
          <div>
            <span>工号：</span>
            <span v-for="(item, index) in gonghao" :key="index">{{ item }}<span
                v-if="index != gonghao.length - 1">、</span></span>
          </div>
          <div style="padding-left: 10px;">
            <span>部件图号：</span>
            <span v-for="(item, index) in bjth" :key="index">{{ item}}
              <span v-if="index != bjth.length - 1">、</span></span>
          </div>
      </div>
      <div style="position: absolute;top: 52px;right: 27px;">
        <el-button type="primary" size="mini" @click="download">模版下载</el-button>
      </div>
        <div v-loading="loading" element-loading-text="加载中..." >
            <el-table :data="problemList" :header-cell-style="tableHeaderColor" id="out-table2" border height="470px"
            :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
            <el-table-column align="center" type="index" label="序号" width="50">
            </el-table-column>
            <el-table-column align="center" prop="mommaterial" label="材质">
            </el-table-column>
            <el-table-column align="center"  prop="momoutsidediameter" label="外径">
            </el-table-column>
            <el-table-column align="center" prop="momwallthickness" label="壁厚">
            </el-table-column>
            <el-table-column align="center" prop="mommaterialrate" label="原材料利用率">
            </el-table-column>
            <el-table-column align="center"  width="80" prop="momsubmitstatus" label="是否提交">
              <template slot-scope="{row}">
                  <el-tag type="warning" effect="dark" v-if="row.momsubmitstatus==0">否</el-tag>
                  <el-tag type="success" effect="dark" v-else>是</el-tag>
              </template>
            </el-table-column>
            <el-table-column align="center" width="80" prop="momcalculatestatus" label="是否计算">
              <template slot-scope="{row}">
                  <el-tag type="warning" effect="dark" v-if="row.momcalculatestatus==0">否</el-tag>
                  <el-tag type="success" effect="dark" v-else>是</el-tag>
              </template>
            </el-table-column>
            <el-table-column align="center" width="80" prop="momimportstatus" label="是否导入">
              <template slot-scope="{row}">
                  <el-tag type="warning" effect="dark" v-if="row.momimportstatus=='0'||row.momimportstatus==null">否</el-tag>
                  <el-tag type="success" effect="dark" v-else>是</el-tag>
              </template>
            </el-table-column>

            <el-table-column align="center" prop="specification" width="380" label="操作">
             <template slot-scope="{row}">
               <div class="flex">
                <el-button type="primary" size="mini" :disabled="row.momsubmitstatus==1&&row.momcalculatestatus==1" @click="problem_decomposition(row,1)">提交排料</el-button>
              <el-button type="primary" size="mini" @click="problem_decomposition(row,2)">问题查看</el-button>
              <el-button type="primary" size="mini" @click="problem_decomposition(row,3)">结果查看</el-button>
              <el-upload  action :limit="1" ref="rawmateriauploadref2" style="width:100px" :show-file-list="false" :http-request="rawmaterialExcel2" :file-list="rawmaterialfileList2">
                  <el-button size="small" @click="problem_decomposition(row,4)" :disabled="row.momimportstatus=='1'" >结果导入</el-button>
              </el-upload>
               </div>
             </template>
            </el-table-column>
          </el-table>
          </div>
      <span slot="footer" class="dialog-footer">
        <el-button type="primary" size="mini" :disabled="disabled" @click="cancellation(2)">重 排</el-button>
        <el-button type="primary" size="mini" :disabled="disabled" @click="saveclick(2)">合 并</el-button>
      </span>
    </el-dialog>
    <el-dialog
        :title="dialogVisibletitle"
        :visible.sync="dialogVisible"
        :close-on-click-modal="false"
        center
        width="50%"
        :before-close="handleClose">
        <div v-if="dialogVisibletitle=='问题查看'">{{ momproblemjson }}</div>
        <div v-else>{{ momresultjson }}</div>
        <span slot="footer" class="dialog-footer">
          <el-button type="primary" @click="dialogVisible = false">确 定</el-button>
        </span>
    </el-dialog>
  </div>
</template>
<script>
// import axios from 'axios';
import {read,utils } from 'xlsx';
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  components: {VTable},
  //数据================
  props: {
    visible1: Boolean,
  },
  data() {
    return {
      import_Dataindex:0,
      isoptions: [
        {
          value: "否",
          label: "否",
        },
        {
          value: "是",
          label: "是",
        },
      ],
      import_select_Data:[],
      import_Data:[],
      Quotaverification:[],
      import_popuptitle:'',
      import_popup:false,    //原材料导入弹窗
      fileListyuancail2:[],
      import_select_Data:[],   //原材料导入已解析完的数据  选中数据
      eltabList: [ //tab切换的数组
          { lable: "导入情况", name: "1" },
          { lable: "定额校验", name: "2" },
        ],
      activeName: "1",
        // 定额表头
        Quotaverification_columns:[{
        label: "序号",
          slot: "index",
          width:'60',
          align: "center",
      },{
        label: "材质",
          slot: "momMaterialQuality",
          align: "center",
      },{
          label: "外径",
          align: "center",
          slot: "momOutsideDiameter",
        },
        {
          label: "壁厚",
          slot: "momWallThickness",
          align: "center",
        },
        {
          label: "定额长度",
          slot: "momquota2",
          align: "center",
        },{
          label: "导入长度",
          slot: "momLength",
          align: "center",
        },{
          label: "超定额比例",
          slot: "ratio",
          align: "center",
        },{
          label: "是否超定额",
          slot: "momisextended",
          align: "center",
        }],



      displayshow:false,

      dialogVisible:false,
      dialogVisibletitle:'',  //问题查看标题
      momproblemjson:{},
      momresultjson:{},
      gonghao:[],
      bjth:[],
      problemList:[],   //问题列表数据
      problem_show:false,   //问题分解弹窗

      disabled: true,
      Preview: false, //预览弹窗
      Previewdisabled:false,   //预览按钮控制
  
      Discharging_process: false, //排料过程弹窗
      Discharge_results: false, //排料结果弹窗
      Discharge_results_data: [], //排料结果数据
      searchFrom: {},
      loading: false,
      addFrom: {},
      tableData: [],
      momjobnumbers: [], //工号
      mompartsdrawingnumbers: [], //部件图号
      mommaterials: [],
      arrlist: [], //数据

      formdatas: {},
      options: [
        {
          value: "否",
          label: "否",
        },
        {
          value: "是",
          label: "是",
        },
      ],
      fileList: [],
      value: "",
      partorderplanids: [], //部件订单
      uuid: "",
      dischargingResult: {}, //排料结果
      materialVo: {}, //排料记录
      get_purecut_result:false, 
      formdatajson:{},   //下载json
      downloadjsonshow:false,
      problemid:'',
      rawmaterialfileList2:[]
    };
  },
  //函数================
  methods: {
    styleBacks({ row, column, rowIndex, columnIndex }) {
      if (row.momisextended == '是') {
        return { color: "red" };
      }
    },
    // 收起 展开
    is_showclick(index){
      this.arrlist[index].is_show=!this.arrlist[index].is_show
    },
     // 获取定额数据
     get_queryQuotaList(){
      let [momComponentDrawingNo,momJobNumber,momComponentOrderId,selectData]=[[],[],[], window.localStorage.getItem('selectData')]
      selectData=JSON.parse(selectData)
      selectData.forEach(item=>{
      momComponentDrawingNo.push(item.mompartsdrawingnumber)
      momJobNumber.push(item.momjobnumber)
      momComponentOrderId.push(item.id)
    })
    let materialDischargeRecord={

      momComponentDrawingNo:momComponentDrawingNo.join(","),
      momJobNumber:momJobNumber.join(","),
      momComponentOrderId:momComponentOrderId.join(",")
    }
    let datas={
      materialDischargeRecord:materialDischargeRecord,
      materialsDischarger:this.import_Data,
    }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryQuotaList",datas).then((res) => {
           if(res.status===200){
            if(res.data.status == 200){
              const dataList = res.data.data || [];
              if(dataList && dataList.length > 0){
                dataList.forEach((item,index)=>{
                  item.index=Number(index)+1
                })
              }
              this.Quotaverification = dataList
            } else {
              this.Quotaverification = []
              this.$notify.error({  title: '错误', message: res.data.message || res.data.info || '查询失败！'});
            }
           }else{
            this.$notify.error({  title: '错误', message: res.info});
           }
        });
    },
    // 点击材料调整按钮
    Material_adjustment(index){
      this.import_Dataindex=index
      this.import_popuptitle='材质分组'+Number(index+1)+'材料调整'
      this.import_popup=true
    },
    //解析excel
    analysis2(file) {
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
    getExcelyuancail2(file) {
      const types = file.file.name.split(".")[1]; //获取文件后缀
      const fileType = ["xlsx", "xls"].some((item) => item === types);
      if (!fileType) {
        this.$message("格式错误！请重新选择");
        this.fileListyuancail2 = []; //清空数据
        return;
      }
      this.loading=true
      this.analysis2(file).then((tableJson) => {
        if (tableJson && tableJson.length > 0) {
          //成功解析出数据
          let dataExcel = tableJson[0];
          const result = dataExcel.sheet.map((obj) => {
            return {
              momMaterialQuality: obj["材质（必填）"],
              guige:obj['规格（必填）'],
              momRealMaterialQuality: obj["真实材质（必填）"],
              momRealSpecifications:obj['真实规格（必填）'],
              // momOutsideDiameter: obj["外径（必填）"],
              // momWallThickness: obj["壁厚（必填）"],
              momLength: obj["长度（必填）"],
              momRootNumber: obj["数量（必填）"],
              momIsUse: obj["是否必用是/否（必填）"],
            };
          });
          let [MomMaterialQuality2,show]=['',true]
          for (let index = 0; index < result.length; index++) {
                this.loading=false
                this.fileListyuancail2 = []; //清空数据
               MomMaterialQuality2=result[index].momMaterialQuality+result[index].momOutsideDiameter+result[index].momWallThickness
              if(!result[index].momMaterialQuality){
                this.$message.error("表格第"+Number(index+1)+"行的材质字段为空，请重新编辑后导入！");return
              }
              if(!result[index].guige){
                this.$message.error("表格第"+Number(index+1)+"行的规格字段为空，请重新编辑后导入！");return
              } 
              if(!result[index].momLength){
                this.$message.error("表格第"+Number(index+1)+"行的长度字段为空，请重新编辑后导入！");return
              }
              if(!result[index].momIsUse){
                this.$message.error("表格第"+Number(index+1)+"行的是否必用字段为空，请重新编辑后导入！");return
              }
          }
          if(show==true){
            this.$message.success("数据导入成功！");
            result.forEach(item=>{
              item.guige3=item.guige
              if(!item.momRealMaterialQuality){
                item.momRealMaterialQuality=item.momMaterialQuality
              }
              if(!item.momRealSpecifications){
                item.momRealSpecifications=item.guige3
              }
              if(item.momRealMaterialQuality==item.momMaterialQuality&&item.guige==item.momRealSpecifications){
                item.momIsSubstitute=0
              }else{
                item.momIsSubstitute=1
              }
              item.guige=item.guige.split('*')
              item.waijing=item.guige[0].split('φ')
            })
            result.forEach(item=>{
              item.momOutsideDiameter=item.waijing[1]
              item.momWallThickness=item.guige[1]
            })
            this.import_Data = result;
            this.fileListyuancail2 = []; //清空数据
            this.get_queryQuotaList();   //获取定额数据
          }
        }else{
          this.fileListyuancail2 = []; //清空数据
          this.loading=false
          this.$message.error("数据导入失败！");
        }
        setTimeout(() => {
          this.loading=false
        }, 500);
      });
    },
    //原材料弹窗确认按钮  
    selectYCLDataclick() {
      if (this.import_Data.length == 0) {
        this.$message.error("请先导入原材料数据！");return
      }
      if (this.import_select_Data.length == 0) {
        this.$message.error("请选择原材料数据！");return
      }
     
    let [momComponentOrderIds,Stock,momComponentDrawingNo,momJobNumber,momComponentOrderId,selectData]=[[],[],[],[],[], window.localStorage.getItem('selectData')]
    selectData=JSON.parse(selectData)
    selectData.forEach(item=>{
      momComponentDrawingNo.push(item.momcomponentdrawingno)
      momJobNumber.push(item.momjobnumber)
      momComponentOrderId.push(item.id)
      momComponentOrderIds.push(item.momproductionorderid)
    })
    let materialDischargeRecord={
      momComponentDrawingNo:momComponentDrawingNo.join(","),
      momJobNumber:momJobNumber.join(","),
      id:momComponentOrderId.join(","),
      momComponentOrderId:momComponentOrderIds.join(","),
      momMaterialQuality:this.arrlist[this.import_Dataindex].mommaterial,
      momSpecifications:this.arrlist[this.import_Dataindex].specification
    }
    let datas={
        materialDischargeRecord:materialDischargeRecord,
        materialsDischarger:this.import_select_Data,
      }
      this.import_Data.forEach(item=>{
        Stock.push({
            stock_demand:item.momRootNumber,
            Is_Must:item.momIsUse,
            stock_length:item.momLength,
        })
      })
  
    this.loading=true
    this.$http.post(`/api/dgmompt/dgmomgl/v1.0/Material/reImportRawMaterials`,datas).then((res) => {
      this.loading=false
           if(res.status===200){
            if(res.data.status == 200){
              this.selectYCLDataclick_close()
              this.$notify.success({  title: '导入成功', message: res.data.message || res.data.info || '导入成功！'});
              this.arrlist[this.import_Dataindex].Stock=Stock
            } else {
              this.$notify.error({  title: '错误', message: res.data.message || res.data.info || '导入失败！'});
            }
           }else{
            this.$notify.error({  title: '错误', message: res.info});
           }
           setTimeout(() => {
            this.disabled=false
           }, 1000);
        });
    },
    // 原材料导入弹窗关闭事件
    selectYCLDataclick_close() {
      this.loading=false
      this.import_popup = false;
      this.Quotaverification=[]
      this.import_Data = [];
      this.import_select_Data = [];
    },

    // 材料调整下载模版
    import_Datadownload(){
      var link= "/wlgljsy101/static/word/ycl.xls";  //文件路径,附件名称要改成英文的
        var a=document.createElement("a");
        a.download="原材料导入模板.xls";  //原本的中文名
        a.href = link;
        a.click()
    },

    // 单问题导入模板下载
    download() {
      var link= "/wlgljsy101/static/word/Singleproblem.xlsx";  //文件路径,附件名称要改成英文的
        var a=document.createElement("a");
        a.download="单问题导入模板.xlsx";  //原本的中文名
        a.href = link;
        a.click()
    },
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:35px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 问题解说 导入结果
    rawmaterialExcel2 (file) {
      const types = file.file.name.split(".")[1]; //获取文件后缀
      const fileType = ["xlsx", "xls"].some((item) => item === types);
      if (!fileType) {
        this.rawmaterialfileList2 = []; //清空数据
        this.$message("格式错误！请重新选择");
        this.$refs.rawmateriauploadref2.clearFiles();
        return;
      }
      this.$Loading.service();
      this.uploadrawmaterial2(file)
      this.$refs.rawmateriauploadref2.clearFiles();
    },
    // 导入切法数据  请求后台接口
    async uploadrawmaterial2 (file) {
      let that=this;
      const formData = new FormData()
      formData.append('file', file.file)
      let res = await fetch("/api/dgmompt/dgmomgl/v1.0/Material/problemResultImport?problemid="+this.problemid, {
        method: "post",
        headers: {
          "Content-Type": "multipart/form-data"
        }, body: formData
      })
      this.loading = false;
      res.json().then((data) => {
        this.disabled = false
        this.rawmaterialfileList2 = []; //清空数据
        this.$refs.rawmateriauploadref2.clearFiles();
        let loadingInstance = this.$Loading.service();
        this.$nextTick(() => {loadingInstance.close();}); 
        if (data.status == 200) {
            this.get_queryProblemDisasmList()
          this.$notify.success({ title: '成功', message: data.info });
        } else {
          this.$notify.error({ title: '错误', message: data.info||'系统错误！' });
        }
      })

    },

    handleClose(){
      this.dialogVisible=false
    },
    // 获取问题分解列表
    get_queryProblemDisasmList(){
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryProblemDisasmList",{mompljlbid: window.localStorage.getItem("mompljlbid")}).then((res) => {
            if(res.status==200){
              if(res.data.status == 200){
                this.problemList = res.data.data || []
              } else {
                this.problemList = []
                this.$notify.error({  title: '错误', message: res.data.message || res.data.info || '查询失败！'});
              }
            }else{
              this.$notify.error({  title: '错误', message: res.info});
            }
        });
    },
    // 问题分解列表操作按钮  提交排料  问题查看  结果查看
    problem_decomposition(row,type){
      if(type==1){
        this.loading=true
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/getNestSubResult",{id:row.id}).then((res) => {
          this.loading=false
            if(res.status==200){
              if(res.data.status == 200){
                this.$notify.success({  title: '成功', message: res.data.message || res.data.info || '操作成功！'});
                this.get_queryProblemDisasmList()
              } else {
                this.$notify.error({  title: '错误', message: res.data.message || res.data.info || '操作失败！'});
              }
            }else{
              this.$notify.error({  title: '错误', message: res.info});
            }
        });
      }else if(type==2){
        this.dialogVisible=true
        this.dialogVisibletitle='问题查看'
        this.momproblemjson=JSON.parse(row.momproblemjson)
      }else if(type==3){
        this.dialogVisible=true
        this.dialogVisibletitle='结果查看'
        this.momresultjson=JSON.parse(row.momresultjson)
      }else{
        this.problemid=row.id
      }
    },
     // 问题分解弹窗确定
     saveclick (e) {
      if(this.problemList.length==0){
          this.$notify.error({title: '错误',message: '暂无数据可以合并'});return
        }
        this.loading=true
        this.disabled=true
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/getMergeResult",{mompljlbid:window.localStorage.getItem("mompljlbid")}).then((res) => {
          this.loading=false
          this.disabled=false
          if(res.status==200){
            if(res.data.status == 200){
              this.cancellation();
              this.$notify.success({title: '成功',message: res.data.message || res.data.info || '合并成功！'});
            } else {
              this.$notify.error({title: '错误',message: res.data.message || res.data.info || '合并失败！'});
            }
          }else{
            this.$notify.error({title: '错误',message: res.info});
          }
      });
     
    },
    cancellationclose(){
         window.localStorage.removeItem("yuancail_data");
         window.localStorage.removeItem("pid");
          window.localStorage.removeItem("mompljlbid");
          this.confirmprocess()
          this.problem_show=false
          this.problemList=[]
    },
    // 问题分解弹窗取消
    cancellation (e) {
      if(this.problemList.length==0){
           window.localStorage.removeItem("yuancail_data");
            window.localStorage.removeItem("pid");
            window.localStorage.removeItem("mompljlbid");
            this.confirmprocess()
            this.problem_show=false
            this.problemList=[]
           return
          }
      this.$confirm('此操作将会把问题列表和排料数据删除, 是否继续?', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.loading=true
        this.disabled=true
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/deleteMaterialRecordDetail",{mompljlbid:window.localStorage.getItem("mompljlbid")}).then((res) => {
            this.loading=false
            this.disabled=false
            if(res.status==200){
              if(res.data.status == 200){
                window.localStorage.removeItem("yuancail_data");
                window.localStorage.removeItem("pid");
                window.localStorage.removeItem("mompljlbid");
                this.confirmprocess()
                this.problem_show=false
                this.problemList=[]
                this.$message({
                  type: 'success',
                  message: res.data.message || '操作成功!'
                });
              } else {
                this.$message({
                  type: 'error',
                  message: res.data.message || res.data.info || '操作失败！'
                });
              }
            }else{
              this.loading=false
              this.disabled=false
              this.$message({
                type: 'error',
                message: res.info
              });
            }
        });
         
        }).catch(() => {
            
        });
     
    },
    // 下载JSON文件
    downloadjson(){
      // 将JSON数据转化为字符串
      this.downloadjsonshow=true
      var jsonData_str = JSON.stringify(this.formdatajson);
      // 创建一个Blob对象
      var blob = new Blob([jsonData_str], {type: 'text/plain;charset=utf-8'});
      // 创建一个URL对象
      var url = window.URL.createObjectURL(blob);
      // 创建一个a标签
      var a = document.createElement('a');
      a.href = url;
      a.download = 'data.json';
      // 模拟用户点击下载链接
      var evt = document.createEvent('MouseEvents');
      evt.initEvent('click', true, true);
      a.dispatchEvent(evt);
      setTimeout(() => {
        this.downloadjsonshow=false
      }, 1500);
    },
    // 排料进度弹窗查看按钮
    Discharge_results_click(row) {
      this.Discharge_results = true;
    },
    //请求排料服务接口
    async toNestingInterface() {
      this.saveMaterialDischargeRecord(this.materialVo);
    },
    //排料按钮确认事件
    confirmprocess() {
      (this.Discharging_process = false),
        (this.Preview = false), //预览弹窗
        (this.import_Data = []), //导入数据弹窗列表
        (this.import_select_Data = []),
        (this.formdatas = {}),
        (this.arrlist = []);
      this.uuid = "";
      this.$emit("tubeizing-dateclick-showclick");
    },
 
    // 模板下载
    download() {
      window.open("/VuePages/static/word/原材料导入模板.xls");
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
    getExcel(file) {
      const types = file.file.name.split(".")[1]; //获取文件后缀
      const fileType = ["xlsx", "xls"].some((item) => item === types);
      if (!fileType) {
        this.$message("格式错误！请重新选择");
        return;
      }
      this.loading=true
      this.analysis(file).then((tableJson) => {
        if (tableJson && tableJson.length > 0) {
          this.$message.success("数据导入成功！");
          //成功解析出数据
          let dataExcel = tableJson[0];
          const result = dataExcel.sheet.map((obj) => {
            return {
              MomMaterialQuality: obj["材质（必填）"],
              MomDiameter: obj["外径（必填）"],
              MomWallThickness: obj["壁厚（必填）"],
              MomLength: obj["长度（必填）"],
              MomRootNumber: obj["数量（必填）"],
              MomIsUse: obj["是否必用是/否（必填）"],
              momisextended:obj['是否接长是/否（必填）']
            };
          });
          this.import_Data = result;
          this.fileList = []; //清空数据
        }else{
          this.$message.error("数据导入失败！");
        }
        setTimeout(() => {
          this.loading=false
        }, 500);
      });
    },
    // 导入弹窗点击当前行选中
    handleRowClick_import(row) {
      this.$nextTick(() => {
        this.$refs.IMPORT[0].toggleRowSelection(row);
      });
    }, // 多选
    handleSelectionChange_import(e) {
      this.import_select_Data = e;
    },
    selectDataclick() {
      this.$emit("selectclick", this.arrlist);
    },
    //
    selectYCLDataclick_close() {
      this.import_popup = false;
      this.import_Data = [];
      this.import_select_Data = [];
    },

    // 获取数据
    async loadData() {
      let arr = window.localStorage.getItem("selectlist");
      let yuancail_data = JSON.parse(window.localStorage.getItem("yuancail_data"));
      this.yuancail_data=yuancail_data
      let selectlist=JSON.parse(arr);
      let selectlist2=JSON.parse(arr);
      window.localStorage.removeItem("selectlist");
      let [momjobnumbers,mompartsdrawingnumbers,arrlist,arrlist2,mommaterial,partorderplanids,specification2]=[[],[],[],[],[],[],""]
      selectlist.forEach((item, index) => {
        partorderplanids.push(item.partorderplanid);
        item.specification = item.momdiameter + "x" + item.momwallthickness; //规格
        item.formdatas = [];
        item.Stock = [];
        mommaterial.push(item.mommaterial + item.specification);
        selectlist2.forEach((item2, index2) => {
          specification2 = item2.momdiameter + "x" + item2.momwallthickness; //规格
          if (item.specification == specification2 &&item.mommaterial == item2.mommaterial) {
            item.formdatas.push({
              plmname:item2.plmname,
              cid: item2.id,
              momJobNumber: item.jobnumber,
              momComponentDrawingNo: item.partsdrawingnumber,
              momComponentOrderId: item.partorderplanid,
              mommaterial: item2.mommaterial,
              partsdrawingnumber: item2.componentdrawingnumber,
              partsdrawingname: item2.componentdrawingname,  //零件名称
              specification: item2.momdiameter + "x" + item2.momwallthickness,
              materialrate: "",
              qty: item2.qty,    //需求数量
              momcuttingsize:item2.len,   //下料尺寸
              cutquantity: "",
              Scr_draw_number:item2.tubepaneldrawingno,   //管屏图号
              Com_draw_number:item2.partsdrawingnumber,
              Parent_node:item2.parentdrawingnumber,
              unweldablearea:item2.unweldablearea,  //不可拼区域
              blankinglength: item2.len, //落料长度
              developedlength: "2000", // 最大焊口
              zjlxh:item2.zjlxh,
              cube_no:Number(item2.zjlxh)-Number(item2.parentzjlxh),
              leftslopeform: "",
              leftslopecorner: "",
              rightslopeform: "",
              rightslopecorner: "",
            });
          }
        });
        item.is_show=true,   //展开收起
        item.materialrate = "99.25"; //原材料利用率
        item.bkpcd = "3000"; //最小不可拼长度
        item.dkyl='5'
        momjobnumbers.push(item.jobnumber);
        mompartsdrawingnumbers.push(item.partsdrawingnumber);
        arrlist.push(item);
      });
      let show = false;
      let mommaterial2 = Array.from(new Set(mommaterial));
      mommaterial2.forEach((item) => {
        arrlist.forEach((item2) => {
          let mommaterial =item2.mommaterial+item2.momdiameter +"x" +item2.momwallthickness;
          if (mommaterial == item && show == false) {
            arrlist2.push(item2);
            show = true;
          }
        });
        show = false;
      });
      this.arrlist = arrlist2;
      if(yuancail_data.length>0){
        arrlist.forEach(item=>{
          yuancail_data.forEach(items=>{
            if(item.mommaterial+item.momdiameter+'x'+item.momwallthickness==items.mommaterialquality+items.momspecifications){
              item.Stock.push({
                    stock_length:items.momlength,
                    stock_demand:items.momrootnumber,
                    Is_Must:items.momisuse,
              })
            }
          })
        })
      }
      this.partorderplanids = Array.from(new Set(partorderplanids));
      this.momjobnumbers = Array.from(new Set(momjobnumbers));
      this.mompartsdrawingnumbers = Array.from(new Set(mompartsdrawingnumbers));
    },
    // 默认事件，无需改动
    selectRow(row) {
      this.selectID = row.id;
      this.$refs.ELTABLE.toggleRowSelection(row, true);
    },
    tableRowClassName({ row, rowIndex }) {
      if (row.id === this.selectID) {
        return "select-bg";
      }
      return "";
    },
    cancel() {
      this.displayshow=false
      this.$emit("update:visible1", false);
    },
    // 生成uuid
    uuidfun() {
      var s = [];
      var hexDigits = "0123456789abcdef";
      for (var i = 0; i < 36; i++) {
        s[i] = hexDigits.substr(Math.floor(Math.random() * 0x10), 1);
      }
      s[14] = "4"; // bits 12-15 of the time_hi_and_version field to 0010
      s[19] = hexDigits.substr((s[19] & 0x3) | 0x8, 1); // bits 6-7 of the clock_seq_hi_and_reserved to 01
      s[8] = s[13] = s[18] = s[23] = "-";
      var uuid = s.join("");
      return uuid;
    },
    //预览
    save(e) {
      let [gonghao,bjth]=[[],[]]
      for (let index = 0; index < this.arrlist.length; index++) {
           gonghao.push(this.arrlist[index].jobnumber)
           bjth.push(this.arrlist[index].partsdrawingnumber)
          if(this.arrlist[index].Stock.length==0){
            this.$notify.error({  title: '温馨提示', message: '分组'+(index+1)+'的原材料数据为空，不能进行排料！'});return
          }
      }
      this.gonghao=Array.from(new Set(gonghao));
      this.bjth=Array.from(new Set(bjth));
      const integer = /^\+?[1-9][0-9]*$/;//正整数
      this.uuid = this.uuidfun();
      let formdata = {
        input: {
          "Raw_material_price_m": "10",
          "welding_price_per": "10",
          "Adjacent_Distance": "150",
          "Corner_Distance": "100",
          "Adjacent_Corner_Distance": "500",
          "Min_Welding_Length": "500",
          "evaluate_strategy": "1",
          "id":  window.localStorage.getItem("mompljlbid"),
          data: [],
        },
      };
      let [Stocklength,materialratelist,materialratelistleng,bkpcd,bkpcdshow,dkylshow]=[true,[],true,[],true,true]
      this.arrlist.forEach((item, index) => {
        if (item.materialrate == "") {
          Stocklength=false
          materialratelistleng = false;
          materialratelist.push("材质分组" + Number(index + 1));
          return;
        }
        if(!item.bkpcd){
          Stocklength=false
          bkpcdshow = false;
          bkpcd.push("材质分组" + Number(index + 1));
          return;
        }
        if(!item.dkyl){
          Stocklength=false
          dkylshow = false;
          bkpcd.push("材质分组" + Number(index + 1));
          return;
        }
        if (Stocklength == true) {
          let [Pipe,Stock]=[[],[]]
          formdata.input.data.push({
            material: item.mommaterial,
            specifications: 'φ'+item.specification,
            Target_Util_Rate: item.materialrate,
            Pipe: Pipe,
            Stock: Stock,
          });
          item.formdatas.forEach((items, index2) => {
            if (item.mommaterial == items.mommaterial) {
              Pipe.push({
                figure_number: items.Parent_node,
                "jlxh": items.zjlxh,  
                "cube_no": items.cube_no,
                "Com_draw_number": items.Com_draw_number,  //部件图号
                "Parent_node": items.partsdrawingnumber,  
                "Scr_draw_number":items.Scr_draw_number,   //管屏图号
                "pipe_length": items.blankinglength,  //落料长度
                "pipe_demand": items.qty,  //需求数量
                "Max_Weldingjoint_Number": items.developedlength, //最大焊口
                "Unweldable_Area": []   //不可拼区域
              });
            }
          });
          item.Stock.forEach((item3, index3) => {
            Stock.push({
              stock_length: item3.stock_length,
              stock_demand: item3.stock_demand,
              must_use: item3.Is_Must == "是" ? "0" : "1", //'0'表示必用，'1'表示非必用
            });
          });
          this.formdatas = formdata;
        }
      });
      if (materialratelistleng == false ) {
          this.$notify.error({  title: '温馨提示', message: materialratelist+'原材料利用率不能为空！'});
          return;
      }else if(bkpcdshow==false){
        this.$notify.error({  title: '温馨提示', message: bkpcd+'最小不可拼长度不能为空！'});
          return;
      }else if(dkylshow==false){
        this.$notify.error({  title: '温馨提示', message: bkpcd+'刀口余量不能为空！'});
          return;
      } else {
        if(e==1){
          this.displayshow=true;return
        }
       
        let materialVo = {
          materialsDischarger: [],
          layoutDetailses: [],
          materialDischargeRecord: {},
        };
        // 原材料利用率数据  切法数量数据
        let [momMaterialRate,momDischarger,partorderplanid,rowlength,Stocktotal]=[[],[],[],0,0]
        this.arrlist.forEach((item) => {
          item.rowlength=0
          item.rowtotal=0
          momMaterialRate.push(item.mommaterial+'/'+item.momdiameter+'x'+item.momwallthickness+':'+item.materialrate);
          momDischarger.push(item.cutquantity);
          partorderplanid.push(item.partorderplanid)
          item.formdatas.forEach((item3) => {
            materialVo.layoutDetailses.push({
              id: this.uuidfun(),   //uuid
              mompljlbid: window.localStorage.getItem("mompljlbid"),  //主列表id
              momjobnumber: item3.momJobNumber,    //工号
              momcomponentdrawingno: item3.partsdrawingnumber,  //零件图号
              mompartname: item3.partsdrawingname,   //部件名称
              momdemandquantity: item3.qty,    //需求数量
              mompartsorderid: item3.cid,    //零件订单id
              mommaterialquality: item.mommaterial,   //材质
              momspecifications: item.specification,   //规格
              momblankinglength: item3.blankinglength,   //落料长度
              momoutsidediameter:item.momdiameter,   //外径
              momwallthickness:item.momwallthickness,  //壁厚
              mommaterialrate: item.materialrate,  //原材料利用率
              momcomponentorderid: item.partorderplanid,  //部件计划id
              mompartsdrawingnumber: item3.momComponentDrawingNo,  //部件图号
              momcuttingsize:item3.momcuttingsize,
              mommaterialclasses:item.plmname
            });
          });
          item.Stock.forEach(element => {
            item.Stocktotal=0
            element.rowtotal=0
          });
        });
        for (let index = 0; index < this.arrlist.length; index++) {
          for (let index3 = 0; index3 <  this.arrlist[index].Stock.length; index3++) {
            this.arrlist[index].Stocktotal+=Number(this.arrlist[index].Stock[index3].stock_demand)
            this.arrlist[index].Stock[index3].rowtotal+=Number(Number(this.arrlist[index].Stock[index3].stock_demand)*Number(this.arrlist[index].Stock[index3].stock_length))
            this.arrlist[index].rowtotal+=this.arrlist[index].Stock[index3].rowtotal
          }
          for (let index2 = 0; index2 < this.arrlist[index].formdatas.length; index2++) {
            this.arrlist[index].rowlength+=Number(this.arrlist[index].formdatas[index2].qty)
            this.arrlist[index].formdatas[index2].rowlength=Number(this.arrlist[index].formdatas[index2].qty)*Number(this.arrlist[index].formdatas[index2].blankinglength) 
            if(Number(this.arrlist[index].formdatas[index2].rowlength)+Number(this.arrlist[index].dkyl)*(Number(this.arrlist[index].rowlength)-1-Number(this.arrlist[index].Stocktotal))>this.arrlist[index].rowtotal){
            this.$message.error({  title: '错误', message: '分组'+Number(index+1)+'原材料输入不足，请增加原材料后重新进行排料'});return
           }
          }
        }
        this.Preview = true;
        //排料记录表数据
        let uniqueArray =Array.from(new Set(partorderplanid));
        materialVo.materialDischargeRecord.momComponentDrawingNo =this.mompartsdrawingnumbers.join(",");// 部件图号
        materialVo.materialDischargeRecord.momMaterialRate =momMaterialRate.join(",");// 材质/规格:利用率
        materialVo.materialDischargeRecord.momJobNumber =this.momjobnumbers.join(",");// 工号
        materialVo.materialDischargeRecord.id = window.localStorage.getItem("mompljlbid");
        materialVo.materialDischargeRecord.momComponentOrderId =uniqueArray.join(","); //部件计划id
        this.materialVo = materialVo;
        this.formdatajson=formdata
      }
    },

    //保存排料记录
    async saveMaterialDischargeRecord(materialVo,show) {
      this.Previewdisabled=true
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/getDisasmResult",JSON.stringify(this.formdatas)).then((res) => {
          // console.log('传输排料软件接口',res);
            if(res.status==200){
              if(res.data.status == 200){
                this.$message({message: res.data.message || '数据已成功传输到排料软件！', type: 'success'});
                this.problem_show=true;
                this.disabled=false
                this.problemList = res.data.data || []
                 // 传输给后端接口的数据
                this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/saveDischargeRecord",JSON.stringify(materialVo)).then((res) => {
                  if(res.status == 200){
                    if(res.data.status == 200){
                      // 保存成功
                    } else {
                      this.$notify.error({ title: '错误', message: res.data.message || res.data.info || '保存失败！'});
                    }
                  } else {
                    this.$notify.error({ title: '错误', message: res.info});
                  }
                });
                setTimeout(() => {
                  this.Previewdisabled=false
                }, 500);
              } else {
                this.$notify.error({  title: '错误', message: res.data.message || res.data.info || '传输失败！'});
              }
            }else{
              this.$notify.error({  title: '错误', message: res.info});
            }
        });
      // }
     
     
    },
  },
  computed: {},
  //周期================
  created() {
    this.uuid = this.uuidfun();
  },
  mounted() {
  },
  destroy() {},
};
</script>
<style>
.is_show:hover{
  color:var(--color)
}
.is_show{
  cursor: pointer;
  margin-left: 30px;
  margin-right: 10px;
}
.flex {
  display: flex;
}
/* 样式  */
.modal_view {
  width: 100%;
  display: flex;
  flex-wrap: wrap;
}
.modal_view > div {
  width: 33%;
  padding-bottom: 14px;
}
.formheader_form > div {
  display: flex;
  align-items: center;
}

.formheader_form {
  width: 100%;
  display: flex;
  align-items: center;
  padding: 10px 0;
}

.searchFrom_header > div > div {
  padding-right: 10px;
}

.searchFrom_header {
  width: 100%;
  display: flex;
  align-items: center;
  justify-content: space-between;
  border-bottom: 1px solid #dedada;
  margin-bottom: 10px;
  padding-bottom: 10px;
}

.modal-bg {
  height: 650px;
  width: 90%;
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  z-index: 10;
  background-color: #fff;
  padding: 20px;
  border-radius: 8px;
}
</style>