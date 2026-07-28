<template>
  <div>
    <el-dialog title="生产订单-排料" :close-on-click-modal="false" :visible.sync="visible1" width="88%" top="4vh"
      :before-close="cancel" center :show-close="false">
      <el-form :model="searchFrom" label-width="100px" class="fx fx-warp">
        <div class="searchFrom_header" style="margin-top: 0;">
          <div class="flex" style="align-items:center">
            <div class="header_titles">
              <span>工号：</span>
              <span v-for="(item, index) in momjobnumbers" :key="index">{{ item
              }}<span v-if="index != momjobnumbers.length - 1">，</span></span>
            </div>
            <div class="header_titles">
              <span>部件图号：</span>
              <span v-for="(item, index) in mompartsdrawingnumbers" :key="index">{{ item }}
                <span v-if="index != mompartsdrawingnumbers.length - 1">，</span></span>
            </div>
            <div class="header_titles">
              <span>刀口余量：</span>
              <el-input v-model="dkyl" style="width: 100px" placeholder="请输入"
                oninput="value=value.replace(/[^\d]|^[0]/g, '')" clearable type="number" maxlength="7"
                size="mini"></el-input>
            </div>
            <div><el-button type="primary" @click="BatchModify_change" :disabled="!dkyl">批量修改</el-button></div>
          </div>
        </div>
      </el-form>
      <div style="height: 66vh; overflow: auto">
        <!-- 分组循环数据 -->
        <div v-for="(item, index) in arrlist" :key="index">
          <el-form :model="searchFrom" label-width="100px" class="fx fx-warp">
            <div class="formheader_form" style="padding: 0;">
              <div style="font-size: 17px;font-weight: 500;padding-right: 30px;font-weight: 600;">
                <div v-if="displayshow">
                  <div v-if="item.Feedratio <= 99.25">
                    <div
                      style="background-color: rgb(103, 194, 58);width: 10px;height: 10px;border-radius: 50%;margin-right: 10px;">
                    </div>
                    <div style="width: 72px;"></div>
                  </div>
                  <div v-if="item.Feedratio > 99.25 && item.Feedratio < 99.80">
                    <div
                      style="background-color: #e6a23c;width: 10px;height: 10px;border-radius: 50%;margin-right: 10px;">
                    </div>
                    <div style="width: 72px;"></div>
                  </div>
                  <div v-if="item.Feedratio > 99.80" style="display: flex;align-items: center;">
                    <div style="background-color: red;width: 10px;height: 10px;border-radius: 50%;"></div><span
                      style="font-weight: 400;font-size: 13px;padding-right: 10px;color: red;">需要加料</span>
                  </div>
                </div>
                <span style="font-weight: 600;font-size: 15px;">材质分组{{ index + 1 }}</span>
              </div>
              <div style="width: 180px;" class="header_titles"> <span>材质：</span> {{ item.mommaterial }}</div>
              <div style="width: 120px" class="header_titles"> <span>规格：</span> {{ item.formdatas[0].specification }}
              </div>
              <div style="width: 120px" v-if="displayshow" class="header_titles"> <span>供料比：</span> {{ item.Feedratio }}
              </div>
              <!-- <div style="padding-left: 20px">原材料利用率：</div>
                <el-input
                  v-model="item.materialrate"
                  style="width: 120px"
                  placeholder="请输入"
                  clearable
                  type="number"
                  maxlength="7"
                  size="mini"
                ></el-input> -->
              <div class="header_titles">
                <span>短小料排料边界：</span>
                <el-input v-model="item.bkpcd" style="width: 100px" placeholder="请输入"
                  oninput="value=value.replace(/[^\d]|^[0]/g, '')" clearable type="number" maxlength="7"
                  size="mini"></el-input>
              </div>
              <div class="header_titles"> <span>刀口余量：</span> </div>
              <el-input v-model="item.dkyl" style="width: 100px" placeholder="请输入"
                oninput="value=value.replace(/[^\d]|^[0]/g, '')" clearable type="number" maxlength="7"
                size="mini"></el-input>
              <div class="is_show" v-if="displayshow" @click="is_showclick(index)">
                {{ item.is_show ? '收起' : '展开' }}分组 <span><i
                    :class="item.is_show ? 'el-icon-arrow-up' : 'el-icon-arrow-down'"></i></span>
              </div>
              <el-button v-if="displayshow" @click="Material_adjustment(index)">材料调整</el-button>
            </div>
          </el-form>
          <!-- 表格主体 -->
          <div style="padding-top: 10px;border-top: 1px solid #dedada;margin-top: 10px;"></div>
          <div v-if="item.is_show && displayshow">
            <!-- <h5>生产订单</h5> -->
            <el-table :data="item.formdatas" :header-cell-style="tableHeaderColor" :border="true"
              header-row-class-name="table-title" stripe height="100%">
              <div>
                <el-table-column type="index" fixed="left" align="center" width="55" label="序号"></el-table-column>
                <el-table-column label="零件图号" align="center" prop="partsdrawingnumber" resizable></el-table-column>
                <el-table-column label="零件名称" align="center" width="200" prop="partsdrawingname"
                  resizable></el-table-column>
                <el-table-column label="需求数量" align="center" prop="qty" resizable></el-table-column>
                <el-table-column label="下料尺寸" align="center" prop="momcuttingsize" resizable></el-table-column>
                <el-table-column label="落料长度" prop="blankinglength" align="center" resizable>
                  <template slot-scope="scope">
                    <el-input placeholder="落料长度" maxlength="7" type="number" v-model="scope.row.blankinglength">
                    </el-input>
                  </template>
                </el-table-column>
                <el-table-column label="最大焊口" align="center" prop="developedlength" resizable>
                  <template slot-scope="scope">
                    <el-input placeholder="最大焊口" maxlength="7" type="number" v-model="scope.row.developedlength">
                    </el-input>
                  </template>
                </el-table-column>
                <el-table-column label="不可拼区域" width="400" align="center" prop="unweldablearea" resizable>
                  <template slot-scope="scope">
                    <span>{{ scope.row.unweldablearea || '-' }}</span>
                  </template>
                </el-table-column>
              </div>
            </el-table>
            <!-- 原材料库存 -->
            <div class="flex" style="padding: 10px 0; align-items: center">
              <div>原材料库存</div>
              <span style="padding-left: 20px">材质：{{ item.mommaterial }}</span>
              <span style="padding-left: 20px">规格：{{ item.specification }}</span>
              <el-button size="mini" type="primary" style="margin-left: 20px" @click="addStockRow(index)">添加行</el-button>
              <el-button size="mini" type="success" style="margin-left: 10px" @click="saveStockData(index)">保存</el-button>
            </div>
            <div style="width: 50%; padding-bottom: 20px">
              <el-table :header-cell-style="tableHeaderColor" :data="item.Stock" :border="true" stripe height="200px">
                <el-table-column type="index" fixed="left" width="55" align="center" label="序号"></el-table-column>
                <el-table-column label="长度" align="center"  prop="stock_length" resizable>
                  <template slot-scope="scope">
                    <el-input v-model="scope.row.stock_length" type="number" size="mini" placeholder="请输入长度" @input="methodofcalculation()"></el-input>
                  </template>
                </el-table-column>
                <el-table-column label="数量"  prop="stock_demand" align="center" resizable>
                  <template slot-scope="scope">
                    <el-input v-model="scope.row.stock_demand" type="number" size="mini" placeholder="请输入数量" @input="methodofcalculation()"></el-input>
                  </template>
                </el-table-column>
                <el-table-column label="是否必用" align="center"  prop="Is_Must" resizable>
                  <template slot-scope="scope">
                    <el-select v-model="scope.row.Is_Must" size="mini" placeholder="请选择">
                      <el-option label="否" value="否"></el-option>
                      <el-option label="是" value="是"></el-option>
                    </el-select>
                  </template>
                </el-table-column>
                <el-table-column label="操作" align="center" width="80">
                  <template slot-scope="scope">
                    <el-button size="mini" type="danger" icon="el-icon-delete" @click="deleteStockRow(index, scope.$index)"></el-button>
                  </template>
                </el-table-column>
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
    <!-- 102材料调整弹窗 -->
    <el-dialog :title="import_popuptitle" :visible.sync="import_popup" width="75%" center :close-on-click-modal="false"
      :show-close="true" top="4vh" :before-close="selectYCLDataclick_close">
      <div class="searchFrom_header" style="padding-bottom: 15px; border-bottom: 1px solid #eee;">
        <div class="flex" style="font-size: 14px; justify-content: space-between; align-items: center;">
          <div class="flex">
            <div style="margin-right: 30px;">
              <span style="font-weight: 600;">材质：</span>
              <span>{{ arrlist[import_Dataindex] ? arrlist[import_Dataindex].mommaterial : '' }}</span>
            </div>
            <div style="margin-right: 30px;">
              <span style="font-weight: 600;">规格：</span>
              <span>{{ arrlist[import_Dataindex] ? arrlist[import_Dataindex].specification : '' }}</span>
            </div>
            <div style="margin-right: 30px;">
              <span style="font-weight: 600;">供料比：</span>
              <span :style="{color: getStockStatusColor(import_Dataindex)}">{{ arrlist[import_Dataindex] ? arrlist[import_Dataindex].Feedratio : '0' }}%</span>
              <span v-if="arrlist[import_Dataindex] && arrlist[import_Dataindex].Feedratio > 99.80" style="color: red; margin-left: 10px;">（需要加料）</span>
              <span v-else-if="arrlist[import_Dataindex] && arrlist[import_Dataindex].Feedratio > 99.25" style="color: #e6a23c; margin-left: 10px;">（供料紧张）</span>
              <span v-else style="color: #67c23a; margin-left: 10px;">（供料充足）</span>
            </div>
          </div>
          <div>
            <el-button type="primary" size="small" @click="addStockRow(import_Dataindex)">添加行</el-button>
          </div>
        </div>
      </div>
      <div v-loading="loading" element-loading-text="加载中..." style="padding: 20px 0;">
        <el-table :data="arrlist[import_Dataindex] ? arrlist[import_Dataindex].Stock : []" height="50vh" :border="true" 
          :header-cell-style="tableHeaderColor" header-row-class-name="table-title" stripe>
          <el-table-column type="index" width="60" align="center" label="序号"></el-table-column>
          <el-table-column label="长度" align="center" width="150" prop="stock_length" resizable>
            <template slot-scope="scope">
              <el-input v-model="scope.row.stock_length" type="number" size="small" placeholder="请输入长度" @blur="refreshFeedratio()"></el-input>
            </template>
          </el-table-column>
          <el-table-column label="数量" align="center" width="120" prop="stock_demand" resizable>
            <template slot-scope="scope">
              <el-input v-model="scope.row.stock_demand" type="number" size="small" placeholder="请输入数量" @blur="refreshFeedratio()"></el-input>
            </template>
          </el-table-column>
          <el-table-column label="是否必用" align="center" width="120" prop="Is_Must" resizable>
            <template slot-scope="scope">
              <el-select v-model="scope.row.Is_Must" size="small" placeholder="请选择">
                <el-option label="否" value="否"></el-option>
                <el-option label="是" value="是"></el-option>
              </el-select>
            </template>
          </el-table-column>
          <el-table-column label="操作" align="center" width="100">
            <template slot-scope="scope">
              <el-button size="small" type="danger" icon="el-icon-delete" @click="deleteStockRow(import_Dataindex, scope.$index)"></el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button :disabled="loading" @click="selectYCLDataclick_close">取 消</el-button>
        <el-button :disabled="loading" type="primary" @click="saveStockAndClose()">保存并关闭</el-button>
      </span>
    </el-dialog>
    <!-- 预览弹窗 -->
    <el-dialog title="生产订单-预览" :close-on-click-modal="false" :visible.sync="Preview" width="90%" center top="4vh"
      :show-close="false">
      <div class="searchFrom_header">
        <div class="flex" style="justify-content: space-between;width: 100%;">
          <div class="flex">
            <div class="header_titles">
              <span>工号：</span>
              <span v-for="(item, index) in momjobnumbers" :key="index">{{ item
              }}<span v-if="index != momjobnumbers.length - 1">，</span></span>
            </div>
            <div class="header_titles">
              <span>部件图号：</span>
              <span v-for="(item, index) in mompartsdrawingnumbers" :key="index">{{ item }}
                <span v-if="index != mompartsdrawingnumbers.length - 1">，</span></span>
            </div>
          </div>
          <el-button type="primary" size="mini" class="btncorlor" :disabled="downloadjsonshow"
            @click="downloadjson">下载JSON文件</el-button>
        </div>
        <div></div>
      </div>
      <div style="height: 60vh; overflow: auto">
        <!-- 分组循环数据 -->
        <div v-for="(item, index) in arrlist" :key="index">
          <el-form :model="searchFrom" label-width="100px" class="fx fx-warp">
            <div class="formheader_form" style="padding: 10px 0;">
              <div style="font-size: 15px;font-weight: 600;padding-right: 30px;">材质分组{{ index + 1 }}</div>
              <div style="width: 180px;" class="header_titles"> <span>材质：</span> {{ item.mommaterial }}</div>
              <div style="width: 120px" class="header_titles"> <span>规格：</span> {{ item.formdatas[0].specification }}
              </div>
              <div style="width: 120px" class="header_titles" v-if="displayshow"> <span>供料比：</span> {{ item.Feedratio }}
              </div>
              <!-- <div style="padding-left: 20px">原材料利用率：</div>
              <div>{{ item.materialrate || "-" }}</div> -->
              <div class="header_titles" style="width: 180px"> <span>短小料排料边界：</span> {{ item.bkpcd || "-" }}</div>
              <div class="header_titles"> <span>刀口余量：</span> {{ item.dkyl || "-" }}</div>
              <div class="is_show" v-if="displayshow" @click="is_showclick(index)">
                {{ item.is_show ? '收起' : '展开' }}分组 <span><i
                    :class="item.is_show ? 'el-icon-arrow-up' : 'el-icon-arrow-down'"></i></span>
              </div>
            </div>

          </el-form>
          <!-- 表格主体 -->
          <div v-if="item.is_show && displayshow">
            <!-- <h5>生产订单</h5> -->
            <el-table :data="item.formdatas" :border="true" :header-cell-style="tableHeaderColor"
              header-row-class-name="table-title" stripe height="100%">
              <div>
                <el-table-column type="index" fixed="left" width="55" align="center" label="序号"></el-table-column>
                <el-table-column label="零件图号" align="center" prop="partsdrawingnumber" resizable></el-table-column>
                <el-table-column label="零件名称" align="center" width="270" prop="partsdrawingname"
                  resizable></el-table-column>
                <el-table-column label="需求数量" align="center" prop="qty" resizable></el-table-column>
                <el-table-column label="下料尺寸" align="center" prop="momcuttingsize" resizable></el-table-column>
                <el-table-column label="落料长度" align="center" prop="blankinglength" resizable>
                  <template slot-scope="scope">
                    <el-input placeholder="落料长度" :disabled="disabled" maxlength="7" type="text"
                      v-model="scope.row.blankinglength">
                    </el-input>
                  </template>
                </el-table-column>
                <el-table-column label="最大焊口" align="center" prop="developedlength" resizable>
                  <template slot-scope="scope">
                    <el-input placeholder="最大焊口" :disabled="disabled" maxlength="7" type="text"
                      v-model="scope.row.developedlength">
                    </el-input>
                  </template>
                </el-table-column>
                <el-table-column label="不可拼区域" align="center" prop="developedlength" resizable>
                  <template slot-scope="scope">
                    <el-input placeholder="不可拼区域" :disabled="disabled" maxlength="7" type="text"
                      v-model="scope.row.unweldablearea">
                    </el-input>
                  </template>
                </el-table-column>
              </div>
            </el-table>
            <!-- 原材料库存 -->
            <div class="flex" style="padding: 10px 0; align-items: center;">
              <div>原材料库存</div>
              <span style="padding-left: 20px">材质：{{ item.mommaterial }}</span>
              <span style="padding-left: 20px">规格：{{ item.specification }}</span>
              <el-button size="mini" type="primary" style="margin-left: 20px" @click="addStockRow(index)">添加行</el-button>
              <el-button size="mini" type="success" style="margin-left: 10px" @click="saveStockData(index)">保存</el-button>
            </div>
            <div style="width: 50%; padding-bottom: 20px">
              <el-table :data="item.Stock" :header-cell-style="tableHeaderColor" :border="true"
                header-row-class-name="table-title" height="200px">
                <el-table-column type="index" fixed="left" align="center" width="55" label="序号"></el-table-column>
                <el-table-column label="长度" align="center" prop="stock_length" resizable>
                  <template slot-scope="scope">
                    <el-input v-model="scope.row.stock_length" type="number" size="mini" placeholder="请输入长度" @input="methodofcalculation()"></el-input>
                  </template>
                </el-table-column>
                <el-table-column align="center" label="数量"  prop="stock_demand" resizable>
                  <template slot-scope="scope">
                    <el-input v-model="scope.row.stock_demand" type="number" size="mini" placeholder="请输入数量" @input="methodofcalculation()"></el-input>
                  </template>
                </el-table-column>
                <el-table-column label="是否必用" align="center" prop="Is_Must" resizable>
                  <template slot-scope="scope">
                    <el-select v-model="scope.row.Is_Must" size="mini" placeholder="请选择">
                      <el-option label="否" value="否"></el-option>
                      <el-option label="是" value="是"></el-option>
                    </el-select>
                  </template>
                </el-table-column>
                <el-table-column label="操作" align="center" width="80">
                  <template slot-scope="scope">
                    <el-button size="mini" type="danger" icon="el-icon-delete" @click="deleteStockRow(index, scope.$index)"></el-button>
                  </template>
                </el-table-column>
              </el-table>
            </div>
          </div>

        </div>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button @click="Preview = false" :disabled="Previewdisabled">取消</el-button>
        <el-button type="primary" class="btncorlor" :disabled="Previewdisabled" @click="toNestingInterface">确
          定</el-button>
      </span>
    </el-dialog>

    <!-- 问题列表 -->
    <el-dialog title="问题分解" top="4vh" :visible.sync="problem_show" width="97%" :before-close="cancellationclose"
      :close-on-click-modal="false" :show-close="true" center>
      <div v-loading="loading" element-loading-text="加载中...">
        <div class="flex" style="position: absolute;top: 52px;left: 20px;">
          <div>
            <span>工号：</span>
            <span v-for="(item, index) in momjobnumbers" :key="index">{{ item }}<span
                v-if="index != momjobnumbers.length - 1">、</span></span>
          </div>
          <div style="padding-left: 10px;">
            <span>部件图号：</span>
            <span v-for="(item, index) in mompartsdrawingnumbers" :key="index">{{ item }}
              <span v-if="index != mompartsdrawingnumbers.length - 1">、</span></span>
          </div>
        </div>
        <div style="position: absolute;top: 44px;right: 346px;">
          <el-button type="primary" :disabled="!problemListform.id" size="mini"
            @click="discharge_reault_change(1)">问题查看</el-button>
        </div>
        <div style="position: absolute;top: 44px;right: 252px;">
          <el-button type="primary" :disabled="!problemListform.id" size="mini"
            @click="discharge_reault_change(2)">结果查看</el-button>
        </div>
        <div style="position: absolute;top: 44px;right: 134px;">
          <el-button type="primary" :disabled="!problemListform.id" size="mini"
            @click="discharge_reault_change(3)">获取排料结果</el-button>
        </div>
        <div style="position: absolute;top: 44px;right: 42px;">
          <el-button type="primary" size="mini" @click="download">模版下载</el-button>
        </div>
        <div>
          <el-table :data="problemList" @row-click="handleRowClick_mater" :header-cell-style="tableHeaderColor"
            id="out-table2" border height="67vh" :cell-style="{ padding: '5px 0', 'font-size': '13px' }">
            <el-table-column width="50" label="选择" align="center">
              <template slot-scope="{ row }">
                <el-checkbox v-model="row.isChecked" @change="handleRowClick_mater(row)" />
              </template>
            </el-table-column>
            <el-table-column align="center" type="index" label="序号" width="50">
            </el-table-column>
            <el-table-column align="center" prop="mommaterial" label="材质">
            </el-table-column>
            <el-table-column align="center" prop="momoutsidediameter" label="外径">
            </el-table-column>
            <el-table-column align="center" prop="momwallthickness" label="壁厚">
            </el-table-column>
            <!-- <el-table-column align="center" prop="mommaterialrate" label="原材料利用率">
            </el-table-column> -->
            <el-table-column align="center" prop="Feedratio" label="供料比">
            </el-table-column>
            <el-table-column align="center" prop="momsubmittime" label="提交时间">
            </el-table-column>
            <el-table-column align="center" prop="momcalculatetime" label="计算完成时间">
            </el-table-column>
            <el-table-column align="center" prop="momsubmitstatus" label="是否提交">
              <template slot-scope="{row}">
                <!-- <span>{{ row.momsubmitstatus==0?'否':'是' }}</span> -->
                <el-tag type="warning" effect="dark"
                  v-if="row.momsubmitstatus == '0' || row.momsubmitstatus == null">否</el-tag>
                <el-tag type="success" effect="dark" v-else>是</el-tag>
              </template>
            </el-table-column>
            <el-table-column align="center" prop="momcalculatestatus" label="是否计算">
              <template slot-scope="{row}">
                <!-- <span>{{ row.momcalculatestatus==0?'否':'是' }}</span> -->
                <!-- <el-tag type="warning" effect="dark"
                  v-if="row.momcalculatestatus == '0' || row.momcalculatestatus == null">否</el-tag>
                <el-tag type="success" effect="dark" v-else>是</el-tag> -->
                <el-tag type="warning" effect="dark"
                  v-if="row.momcalculatestatus == '0' && row.momsubmitstatus == '0'">未计算</el-tag>
                <el-tag type="" effect="dark"
                  v-if="row.momcalculatestatus == '0' && row.momsubmitstatus == '1'">计算中</el-tag>
                <el-tag type="success" effect="dark"
                  v-if="row.momcalculatestatus == '1' && row.momsubmitstatus == '1'">已计算</el-tag>
                <el-tag type="danger" effect="dark" v-if="row.momcalculatestatus == '2'">计算失败</el-tag>

              </template>
            </el-table-column>
            <el-table-column align="center" prop="momimportstatus" label="是否导入">
              <template slot-scope="{row}">
                <!-- <span>{{ row.momimportstatus=='0'||row.momimportstatus==null?'否':'是' }}</span> -->
                <el-tag type="warning" effect="dark"
                  v-if="row.momimportstatus == '0' || row.momimportstatus == null">否</el-tag>
                <el-tag type="success" effect="dark" v-else>是</el-tag>
              </template>
            </el-table-column>

            <el-table-column align="center" prop="specification" width="200" label="操作">
              <template slot-scope="{row}">
                <div class="flex">
                  <el-button type="primary" size="mini" :disabled="row.momsubmitstatus == 1"
                    @click="problem_decomposition(row, 1)">提交排料</el-button>
                  <!-- <el-button type="primary" size="mini" @click="problem_decomposition(row, 2)">问题查看</el-button>
                  <el-button type="primary" size="mini" @click="problem_decomposition(row, 3)">结果查看</el-button> -->
                  <el-upload action :limit="1" ref="rawmateriauploadref2" style="width:100px" :show-file-list="false"
                    :http-request="rawmaterialExcel2" :file-list="rawmaterialfileList2">
                    <el-button class="btn" @click="problem_decomposition(row, 4)" :disabled="row.momimportstatus == '1'"
                      size="small">结果导入</el-button>
                  </el-upload>
                </div>
              </template>
            </el-table-column>
          </el-table>
        </div>
        <div style="width:100%;margin:auto;text-align: center;padding-top: 10px">
          <span slot="footer" class="dialog-footer">
            <el-button type="primary" size="mini" :disabled="disabled" @click="cancellation(2)">重 排</el-button>
            <el-button type="primary" size="mini" :disabled="disabled" @click="saveclick(2)">合 并</el-button>
          </span>
        </div>
      </div>
    </el-dialog>

    <el-dialog :title="dialogVisibletitle" :visible.sync="dialogVisible" :close-on-click-modal="false" center top="4vh"
      width="70%" :before-close="handleClose">
      <div v-if="dialogVisibletitle == '问题查看'" style="height:66vh;overflow: auto;">
        <json-viewer :value="momproblemjson" boxed :expand-depth=15 :copyable="copyable"
          theme="my-awesome-json-theme"></json-viewer>
      </div>
      <div v-else style="height:66vh;overflow: auto;">
        <json-viewer :value="momresultjson" boxed :expand-depth=15 :copyable="copyable"
          theme="my-awesome-json-theme"></json-viewer>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button type="primary" @click="dialogVisibleclick">确 定</el-button>
      </span>
    </el-dialog>
  </div>
</template>
<script>
import JsonViewer from 'vue-json-viewer'
import { read, utils } from 'xlsx';
import VTable from "@/components/Table_Component/Table_Component.vue";
export default {
  components: { VTable, JsonViewer },
  //数据================
  props: {
    visible1: Boolean,
  },
  data() {
    return {
      radiotype:1,  //材料调整类型 0覆盖 1追加
      saveStockTimer: null,  //保存原材料数据防抖定时器
      dkyl: '',  //最外层刀口余量
      copyable: {
        copyText: '复制JSON',
        copiedText: 'JSON复制成功'
      },
      import_Dataindex: 0,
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
      import_select_Data: [],
      import_Data: [],
      Quotaverification: [],
      import_popuptitle: '',
      import_popup: false,    //原材料导入弹窗
      fileListyuancail2: [],
      import_select_Data: [],   //原材料导入已解析完的数据  选中数据
      eltabList: [ //tab切换的数组
        { lable: "导入情况", name: "1" },
        { lable: "定额校验", name: "2" },
      ],
      activeName: "1",
      // 定额表头
      Quotaverification_columns: [{
        label: "序号",
        slot: "index",
        width: '60',
        align: "center",
      }, {
        label: "材质",
        slot: "momMaterialQuality",
        align: "center",
      }, {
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
      }, {
        label: "导入长度",
        slot: "momLength",
        align: "center",
      }, {
        label: "超定额比例",
        slot: "ratio",
        align: "center",
      }, {
        label: "是否超定额",
        slot: "momisextended",
        align: "center",
      }],



      displayshow: false,

      dialogVisible: false,
      dialogVisibletitle: '',  //问题查看标题
      momproblemjson: {},
      momresultjson: {},
      gonghao: [],
      bjth: [],
      problemList: [],   //问题列表数据
      problemListform: {},  //单选的问题分解数据
      problem_show: false,   //问题分解弹窗

      disabled: true,
      Preview: false, //预览弹窗
      Previewdisabled: false,   //预览按钮控制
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
      formdatajson: {},   //下载json
      downloadjsonshow: false,
      problemid: '',
      rawmaterialfileList2: []
    };
  },
  //函数================
  methods: {
    // 批量修改刀口余量按钮
    BatchModify_change() {
      this.$confirm('确定要批量修改分组的刀口余量为 ' + this.dkyl + ' 吗?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.arrlist.forEach(item => {
          item.dkyl = this.dkyl
        })
        this.dkyl = ''
        this.$message({
          type: 'success',
          message: '批量修改刀口余量成功!'
        });
      }).catch(() => {
      });
    },
    dialogVisibleclick() {
      this.dialogVisible = false
      this.momproblemjson = {}
      this.momresultjson = {}
    },
    // 点击获取排料结果按钮
    discharge_reault_change(e) {
      if (e == 1) {
        this.problem_decomposition(this.problemListform, 2)
      } else if (e == 2) {
        this.problem_decomposition(this.problemListform, 3)
      } else {
        this.$Loading.service();
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/getNestIdResult", { id: this.problemListform.id }).then((res) => {
          let loadingInstance = this.$Loading.service();
          this.$nextTick(() => { loadingInstance.close(); });
          if (res.status == 200) {
            this.$message({ message: res.info, type: 'success' });
            this.problemListform = {}
            this.get_queryProblemDisasmList();
          } else {
            if (res.info == 'The program is running, wait a minute!') {
              this.$notify.warning({ title: '温馨提示', message: '案例正在计算过程中，请稍等...' });
            } else {
              this.$notify.error({ title: '错误', message: res.info });
            }
          }
        });
      }
    },
    // 问题列表单选
    handleRowClick_mater(row) {
      this.problemListform = row
      if (!row.isChecked) {
        this.problemList.map((item) => {
          if (item.id != row.id) {
            this.$set(item, "isChecked", false);
          } else {
            this.$set(item, "isChecked", true);
          }
        });
      }
    },
    styleBacks({ row, column, rowIndex, columnIndex }) {
      if (row.momisextended == '是') {
        return { color: "red" };
      }
    },
    // 收起 展开
    is_showclick(index) {
      this.arrlist[index].is_show = !this.arrlist[index].is_show
    },
    // 获取定额数据
    get_queryQuotaList() {
      let [momComponentDrawingNo, momJobNumber, momComponentOrderId, selectData] = [[], [], [], window.localStorage.getItem('selectData')]
      selectData = JSON.parse(selectData)
      selectData.forEach(item => {
        momComponentDrawingNo.push(item.mompartsdrawingnumber)
        momJobNumber.push(item.momjobnumber)
        momComponentOrderId.push(item.id)
      })
      let materialDischargeRecord = {

        momComponentDrawingNo: momComponentDrawingNo.join(","),
        momJobNumber: momJobNumber.join(","),
        momComponentOrderId: momComponentOrderId.join(",")
      }
      let datas = {
        materialDischargeRecord: materialDischargeRecord,
        materialsDischarger: this.import_Data,
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryQuotaList", datas).then((res) => {
        // console.log('获取定额数据',res)
        if (res.status === 200) {
          if (res.data) {
            res.data.forEach((item, index) => {
              item.index = Number(index) + 1
            })
          }
          this.Quotaverification = res.data || []
        } else {
          this.$notify.error({ title: '错误', message: res.info });
        }
      });
    },
    // 点击材料调整按钮
    Material_adjustment(index) {
      this.import_Dataindex = index
      // 自动展开该分组
      this.arrlist[index].is_show = true
      // 加载该材质规格的已导入原材料数据到弹窗
      this.loadStockDataByMaterial(index)
      // 设置弹窗标题并打开弹窗
      this.import_popuptitle = '材质分组' + Number(index + 1) + ' 材料调整'
      this.import_popup = true
    },
    // 加载该材质规格的已导入原材料数据
    loadStockDataByMaterial(index) {
      const item = this.arrlist[index]
      const mommaterial = item.mommaterial
      const specification = item.specification || ("φ" + item.momdiameter + "×" + item.momwallthickness)
      
      // 从 yuancail_data 中查找匹配的原材料数据
      const yuancail_data = this.yuancail_data || []
      const matchedData = []
      
      yuancail_data.forEach(items => {
        // 匹配材质和规格（支持多种格式：×、x、X、*）
        const itemSpec = items.momspecifications || ''
        // 生成多种规格格式用于匹配
        const specFormats = [
          item.momdiameter + '×' + item.momwallthickness,
          item.momdiameter + 'x' + item.momwallthickness,
          item.momdiameter + 'X' + item.momwallthickness,
          item.momdiameter + '*' + item.momwallthickness,
        ]
        const specMatch = specFormats.some(spec => spec === itemSpec)
        if (items.mommaterialquality === mommaterial && specMatch) {
          matchedData.push({
            stock_length: items.momlength,
            stock_demand: items.momrootnumber,
            Is_Must: items.momisuse || '否',
            id: items.id || this.uuidfun(),
            isNew: false
          })
        }
      })
      
      // 如果找到匹配的数据，更新Stock数组
      if (matchedData.length > 0) {
        this.arrlist[index].Stock = matchedData
      } else {
        // 如果没有数据，添加一个空行供用户填写
        if (this.arrlist[index].Stock.length === 0) {
          this.addStockRow(index)
        }
      }
      // 重新计算供料比
      this.methodofcalculation()
    },
    // 添加原材料行
    addStockRow(index) {
      this.arrlist[index].Stock.push({
        stock_length: '',
        stock_demand: '',
        Is_Must: '否',
        id: this.uuidfun(),
        isNew: true
      })
    },
    // 删除原材料行
    deleteStockRow(index, rowIndex) {
      this.$confirm('确定要删除该行数据吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.arrlist[index].Stock.splice(rowIndex, 1)
        this.$notify.success({ title: '成功', message: '删除成功' })
        // 重新计算供料比
        this.methodofcalculation()
        // 保存数据到数据库
        this.saveStockData(index)
      }).catch(() => {})
    },
    // 保存原材料数据到数据库
    saveStockData(index) {
      // 清除之前的定时器
      if (this.saveStockTimer) {
        clearTimeout(this.saveStockTimer)
      }
      // 使用防抖机制，500ms后执行保存
      this.saveStockTimer = setTimeout(() => {
        this.doSaveStockData(index)
      }, 500)
    },
    // 实际保存原材料数据
    doSaveStockData(index) {
      const item = this.arrlist[index]
      const Stock = item.Stock || []
      
      // 数据验证
      for (let i = 0; i < Stock.length; i++) {
        const row = Stock[i]
        if (!row.stock_length || Number(row.stock_length) <= 0) {
          this.$notify.warning({ title: '提示', message: '第' + (i + 1) + '行长度必须为正数' })
          return
        }
        if (!row.stock_demand || Number(row.stock_demand) <= 0) {
          this.$notify.warning({ title: '提示', message: '第' + (i + 1) + '行数量必须为正数' })
          return
        }
      }
      
      // 如果没有数据，不需要保存
      if (Stock.length === 0) {
        return
      }
      
      // 构建保存数据
      let selectData = JSON.parse(window.localStorage.getItem('selectData') || '[]')
      let [momComponentDrawingNo, momJobNumber, momComponentOrderId, momComponentOrderIds] = [[], [], [], []]
      selectData.forEach(item => {
        momComponentDrawingNo.push(item.momcomponentdrawingno)
        momJobNumber.push(item.momjobnumber)
        momComponentOrderId.push(item.id)
        momComponentOrderIds.push(item.momproductionorderid)
      })
      
      const materialDischargeRecord = {
        momComponentDrawingNo: momComponentDrawingNo.join(","),
        momJobNumber: momJobNumber.join(","),
        id: momComponentOrderId.join(","),
        momComponentOrderId: momComponentOrderIds.join(","),
        momMaterialQuality: item.mommaterial,
        momSpecifications: item.specification || ("φ" + item.momdiameter + "×" + item.momwallthickness)
      }
      
      // 转换Stock数据格式
      const materialsDischarger = Stock.map(row => ({
        momLength: row.stock_length,
        momRootNumber: row.stock_demand,
        momIsUse: row.Is_Must,
        momMaterialQuality: item.mommaterial,
        momOutsideDiameter: item.momdiameter,
        momWallThickness: item.momwallthickness
      }))
      
      const datas = {
        materialDischargeRecord: materialDischargeRecord,
        materialsDischarger: materialsDischarger,
      }
      
      this.$http.post(`/api/dgmompt/dgmomgl/v1.0/Material/reImportRawMaterials`, datas).then((res) => {
        if (res.status === 200) {
          // 更新isNew标记为false
          Stock.forEach(row => {
            row.isNew = false
          })
          this.arrlist[index].issubmit = 0
          this.methodofcalculation()
          this.$notify.success({ title: '成功', message: '数据保存成功' })
        } else {
          this.$notify.error({ title: '错误', message: res.info || '保存失败' })
        }
      }).catch(() => {
        this.$notify.error({ title: '错误', message: '保存失败，请重试' })
      })
    },
    // 获取供料比状态颜色
    getStockStatusColor(index) {
      if (!this.arrlist[index]) return '#67c23a'
      const feedratio = this.arrlist[index].Feedratio
      if (feedratio > 99.80) {
        return '#f56c6c' // 红色 - 需要加料
      } else if (feedratio > 99.25) {
        return '#e6a23c' // 橙色 - 供料紧张
      } else {
        return '#67c23a' // 绿色 - 供料充足
      }
    },
    // 刷新供料比（编辑后实时更新）
    refreshFeedratio() {
      this.methodofcalculation()
      // 强制更新视图
      this.$forceUpdate()
    },
    // 保存并关闭弹窗
    saveStockAndClose() {
      const index = this.import_Dataindex
      const Stock = this.arrlist[index] ? this.arrlist[index].Stock : []
      
      // 数据验证
      for (let i = 0; i < Stock.length; i++) {
        const row = Stock[i]
        if (!row.stock_length || Number(row.stock_length) <= 0) {
          this.$notify.warning({ title: '提示', message: '第' + (i + 1) + '行长度必须为正数' })
          return
        }
        if (!row.stock_demand || Number(row.stock_demand) <= 0) {
          this.$notify.warning({ title: '提示', message: '第' + (i + 1) + '行数量必须为正数' })
          return
        }
      }
      
      // 如果没有数据，直接关闭
      if (Stock.length === 0) {
        this.import_popup = false
        return
      }
      
      // 执行保存
      this.doSaveStockData(index)
      // 关闭弹窗
      this.import_popup = false
      // 刷新供料比显示
      this.methodofcalculation()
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
      this.loading = true
      this.analysis2(file).then((tableJson) => {
        if (tableJson && tableJson.length > 0) {
          //成功解析出数据
          let dataExcel = tableJson[0];
          const result = dataExcel.sheet.map((obj) => {
            return {
              momMaterialQuality: obj["材质（必填）"],
              guige: obj['规格（必填）'],
              momRealMaterialQuality: obj["真实材质（必填）"],
              momRealSpecifications: obj['真实规格（必填）'],
              // momOutsideDiameter: obj["外径（必填）"],
              // momWallThickness: obj["壁厚（必填）"],
              momLength: obj["长度（必填）"],
              momRootNumber: obj["数量（必填）"],
              momIsUse: obj["是否必用是/否（必填）"],
            };
          });
          let [MomMaterialQuality2, show] = ['', true]
          for (let index = 0; index < result.length; index++) {
            this.loading = false
            this.fileListyuancail2 = []; //清空数据
            MomMaterialQuality2 = result[index].momMaterialQuality + result[index].momOutsideDiameter + result[index].momWallThickness
            if (!result[index].momMaterialQuality) {
              this.$message.error("表格第" + Number(index + 1) + "行的材质字段为空，请重新编辑后导入！"); return
            }
            if (!result[index].guige) {
              this.$message.error("表格第" + Number(index + 1) + "行的规格字段为空，请重新编辑后导入！"); return
            }
            if (!result[index].momLength) {
              this.$message.error("表格第" + Number(index + 1) + "行的长度字段为空，请重新编辑后导入！"); return
            }
            if (!result[index].momIsUse) {
              this.$message.error("表格第" + Number(index + 1) + "行的是否必用字段为空，请重新编辑后导入！"); return
            }
          }
          if (show == true) {
            this.$message.success("数据导入成功！");
            result.forEach(item => {
              item.guige3 = item.guige
              if (!item.momRealMaterialQuality) {
                item.momRealMaterialQuality = item.momMaterialQuality
              }
              if (!item.momRealSpecifications) {
                item.momRealSpecifications = item.guige3
              }
              if (item.momRealMaterialQuality == item.momMaterialQuality && item.guige == item.momRealSpecifications) {
                item.momIsSubstitute = 0
              } else {
                item.momIsSubstitute = 1
              }
              item.guige = item.guige.split('×')
              item.waijing = item.guige[0].split('φ')
            })
            result.forEach(item => {
              item.momOutsideDiameter = item.waijing[1]
              item.momWallThickness = item.guige[1]
            })

            this.import_Data = result;
            this.fileListyuancail2 = []; //清空数据
            this.get_queryQuotaList();   //获取定额数据
          }
        } else {
          this.fileListyuancail2 = []; //清空数据
          this.loading = false
          this.$message.error("数据导入失败！");
        }
        setTimeout(() => {
          this.loading = false
        }, 500);
      });
    },
    //原材料弹窗确认按钮  
    selectYCLDataclick() {
      if (this.import_Data.length == 0) {
        this.$message.error("请先导入原材料数据！"); return
      }
      if (this.import_select_Data.length == 0) {
        this.$message.error("请选择原材料数据！"); return
      }

      let [momComponentOrderIds, Stock, momComponentDrawingNo, momJobNumber, momComponentOrderId, selectData] = [[], [], [], [], [], window.localStorage.getItem('selectData')]
      selectData = JSON.parse(selectData)
      selectData.forEach(item => {
        momComponentDrawingNo.push(item.momcomponentdrawingno)
        momJobNumber.push(item.momjobnumber)
        momComponentOrderId.push(item.id)
        momComponentOrderIds.push(item.momproductionorderid)
      })
      let materialDischargeRecord = {
        momComponentDrawingNo: momComponentDrawingNo.join(","),
        momJobNumber: momJobNumber.join(","),
        id: momComponentOrderId.join(","),
        momComponentOrderId: momComponentOrderIds.join(","),
        momMaterialQuality: this.arrlist[this.import_Dataindex].mommaterial,
        momSpecifications: this.arrlist[this.import_Dataindex].specification
      }
      let datas = {
        materialDischargeRecord: materialDischargeRecord,
        materialsDischarger: this.import_select_Data,
      }
      this.import_Data.forEach(item => {
        Stock.push({
          stock_demand: item.momRootNumber,
          Is_Must: item.momIsUse,
          stock_length: item.momLength,
        })
      })

      this.loading = true
      this.$http.post(`/api/dgmompt/dgmomgl/v1.0/Material/reImportRawMaterials`, datas).then((res) => {
        this.loading = false
        if (res.status === 200) {
          this.selectYCLDataclick_close()
          this.$notify.success({ title: '导入成功', message: res.info });
          // radiotype 0覆盖 1追加
         
          if(this.radiotype == 0){
             this.arrlist[this.import_Dataindex].Stock = Stock
          }else{
             this.arrlist[this.import_Dataindex].Stock =this.arrlist[this.import_Dataindex].Stock.concat(Stock) 
          }
         
          this.arrlist[this.import_Dataindex].issubmit=0
          this.methodofcalculation() //重新计算供料比
        } else {
          this.$notify.error({ title: '错误', message: res.info });
        }
        setTimeout(() => {
          this.disabled = false
        }, 1000);
      });

    },
    // 原材料导入弹窗关闭事件
    selectYCLDataclick_close() {
      this.loading = false
      this.import_popup = false;
      this.Quotaverification = []
      this.import_Data = [];
      this.import_select_Data = [];
    },

    // 材料调整下载模版
    import_Datadownload() {
      var link = "/clf/wlgljsy102/word/ycl.xls";  //文件路径,附件名称要改成英文的
      var a = document.createElement("a");
      a.download = "原材料导入模板.xls";  //原本的中文名
      a.href = link;
      a.click()
    },



    download() {
      var link = "/clf/wlgljsy102/word/Singleproblem.xlsx";  //文件路径,附件名称要改成英文的
      var a = document.createElement("a");
      a.download = "单问题导入模板.xlsx";  //原本的中文名
      a.href = link;
      a.click()
    },
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:35px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 问题解说 导入结果
    rawmaterialExcel2(file) {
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
    async uploadrawmaterial2(file) {
      let that = this;
      const formData = new FormData()
      formData.append('file', file.file)
      let res = await fetch("/api/dgmompt/dgmomgl/v1.0/Material/problemResultImport?problemid=" + this.problemid, {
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
        this.$nextTick(() => { loadingInstance.close(); });
        if (data.status == 200) {
          this.get_queryProblemDisasmList()
          this.$notify.success({ title: '成功', message: data.info });
        } else {
          this.$notify.error({ title: '错误', message: data.info || '系统错误！' });
        }
      })
      // formData.append('file', file.file)
      // axios.post('/api/dgmompt/dgmomgl/v1.0/Material/problemResultImport?problemid='+this.problemid,formData,
      // {
      // headers: { 
      // 'Content-Type': 'multipart/form-data'
      // }
      // }).then(function (res) { //请求成功
      // if(res.status==200){
      //   if(res.data.status==200){
      //     that.get_queryProblemDisasmList()
      //     that.$message({
      //     message: '文件上传成功！',
      //     type: 'success'
      //   });
      //   }else{
      //     that.$message.error(res.data.info||'导入失败：'+res.data.status);
      //   }
      // }
      //   that.rawmaterialfileList2 = []; //清空数据
      //   that.$refs.rawmateriauploadref.clearFiles();
      //   let loadingInstance = that.$Loading.service();
      //   that.$nextTick(() => {loadingInstance.close();}); 
      // })

    },



    handleClose() {
      this.dialogVisible = false
    },
    // 获取问题分解列表
    get_queryProblemDisasmList() {
      this.loading = true
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/queryProblemDisasmList", { mompljlbid: window.localStorage.getItem("mompljlbid") }).then((res) => {
        this.loading = false
        if (res.status == 200) {
          if (res.data && res.data.length > 0) {
            res.data.forEach(item => {
              item.Feedratio = 0
              item.json = JSON.parse(item.momproblemjson)
              item.Feedratio = this.methodofcalculation(item.json)
            })
          }
          this.problemList = res.data
        } else {
          this.$notify.error({ title: '错误', message: res.info });
        }
      });
    },
    // 计算供料比方法
    // methodofcalculation(json) {
    //   let Feedratio = 0 //供料比小于99.25%时显示绿色小圆标识，大于时显示红色（提示需加料）
    //   let counts = 0  //零件总长总长度
    //   let Stocknum = 0 //原材料总长度
    //   json.Pipe.forEach(items => {
    //     counts += Number(items.pipe_demand) * Number(items.pipe_length)
    //   })
    //   json.Stock.forEach(item2 => {
    //     Stocknum += Number(item2.stock_demand) * Number(item2.stock_length)
    //   })
    //   console.log(counts , Stocknum )
    //   Feedratio = ((counts / Stocknum) * 100).toFixed(2)
    //   return Feedratio
    // },
    // 问题分解列表操作按钮  提交排料  问题查看  结果查看
    problem_decomposition(row, type) {
      if (type == 1) {
        this.loading = true
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/getNestSubResult", { id: row.id }).then((res) => {
          this.loading = false
          if (res.status == 200) {
            this.$notify.success({ title: '成功', message: res.info });
            this.get_queryProblemDisasmList()
          } else {
            if (res.info == 'The program is running, wait a minute!') {
              this.$notify.warning({ title: '温馨提示', message: '案例正在计算过程中，请稍等...' });
            } else {
              this.$notify.error({ title: '错误', message: res.info });
            }
          }
        });
      } else if (type == 2) {
        this.dialogVisible = true
        this.dialogVisibletitle = '问题查看'
        this.momproblemjson = JSON.parse(row.momproblemjson)
      } else if (type == 3) {
        this.dialogVisible = true
        this.dialogVisibletitle = '结果查看'
        this.momresultjson = JSON.parse(row.momresultjson)
      } else {
        this.problemid = row.id
      }
    },
    // 问题分解弹窗确定
    saveclick(e) {
      if (this.problemList.length == 0) {
        this.$notify.error({ title: '错误', message: '暂无数据可以合并' }); return
      }
      this.loading = true
      this.disabled = true
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/getMergeResult", { mompljlbid: window.localStorage.getItem("mompljlbid") }).then((res) => {
        this.loading = false
        this.disabled = false
        if (res.status == 200) {
          this.cancellation();
          this.$notify.success({ title: '成功', message: res.info });
        } else {
          this.$notify.error({ title: '错误', message: res.info });
        }
      });

    },
    cancellationclose() {
      window.localStorage.removeItem("yuancail_data");
      window.localStorage.removeItem("pid");
      window.localStorage.removeItem("mompljlbid");
      this.confirmprocess(1)
      this.problem_show = false
      this.problemList = []
    },
    // 问题分解弹窗取消
    cancellation(e) {
      if (this.problemList.length == 0) {
        window.localStorage.removeItem("yuancail_data");
        window.localStorage.removeItem("pid");
        window.localStorage.removeItem("mompljlbid");
        this.confirmprocess()
        this.problem_show = false
        this.problemList = []
        return
      }
      this.$confirm('此操作将会把问题列表和排料数据删除, 是否继续?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.loading = true
        this.disabled = true
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/deleteMaterialRecordDetail", { mompljlbid: window.localStorage.getItem("mompljlbid") }).then((res) => {
          this.loading = false
          this.disabled = false
          if (res.status == 200) {
            window.localStorage.removeItem("yuancail_data");
            window.localStorage.removeItem("pid");
            window.localStorage.removeItem("mompljlbid");
            this.confirmprocess()
            this.problem_show = false
            this.problemList = []
            this.$message({
              type: 'success',
              message: '操作成功!'
            });
          } else {
            this.loading = false
            this.disabled = false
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
    downloadjson() {

      // 将JSON数据转化为字符串
      this.downloadjsonshow = true
      var jsonData_str = JSON.stringify(this.formdatajson);
      // 创建一个Blob对象
      var blob = new Blob([jsonData_str], { type: 'text/plain;charset=utf-8' });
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
        this.downloadjsonshow = false
      }, 1500);
    },
    // 排料进度弹窗查看按钮
    Discharge_results_click(row) {
      this.Discharge_results = true;
    },
    //请求排料服务接口
    async toNestingInterface() {
      if(this.materialVo.layoutDetailses.length==0){
         this.$message({type: 'error',message: '当前数据已全部排料完成！无需再提交'});return
      }
      // console.log(this.materialVo); return
      this.saveMaterialDischargeRecord(this.materialVo);
    },
    //排料按钮确认事件
    confirmprocess(e) {
      this.Preview = false, //预览弹窗
      this.import_Data = [], //导入数据弹窗列表
      this.import_select_Data = [],
      this.formdatas = {},
      this.arrlist = [];
      this.uuid = "";
      this.$emit("tubeizing-dateclick-showclick", e);
    },
    // 点击更新落料长度  更新按钮
    change_blankinglength(e, index) {
      if (e.blankinglength == "") {
        this.$message.warning("请输入落料长度");
        return;
      } else if (e.blankinglengthfloor == "" || e.blankinglengthceiling == "") {
        this.$message.warning("请输入落料长度范围");
        return;
      } else {
        this.arrlist[index].formdatas.forEach((item, index) => {
          if (item.blankinglength == "") {
            item.blankinglength = e.blankinglength;
          } else if (
            item.blankinglength >= e.blankinglengthfloor &&
            item.blankinglength <= e.blankinglengthceiling
          ) {
            item.blankinglength = e.blankinglength;
          }
        });
      }
    },

    // 导入
    test() {
      if (this.$refs.upload.uploadFiles.length === 0) {
        this.$message.warning("没有待上传的文件");
        return;
      }
      this.$refs.upload.submit();
    },
    // (上传文件)
    uploadResult(res) {
      if (res.code === 500) {
        this.$message.error(res);
      } else {
        this.$message.success(res);
      }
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
      this.loading = true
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
              momisextended: obj['是否接长是/否（必填）']
            };
          });
          this.import_Data = result;
          this.fileList = []; //清空数据
        } else {
          this.$message.error("数据导入失败！");
        }
        setTimeout(() => {
          this.loading = false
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
      this.yuancail_data = yuancail_data
      let selectlist = JSON.parse(arr);
      let selectlist2 = JSON.parse(arr);
      window.localStorage.removeItem("selectlist");
      let [momjobnumbers, mompartsdrawingnumbers, arrlist, arrlist2, mommaterial, partorderplanids, specification2] = [[], [], [], [], [], [], ""]
      selectlist.forEach((item, index) => {
        partorderplanids.push(item.partorderplanid);
        item.specification = "φ" + item.momdiameter + "×" + item.momwallthickness; //规格
        item.formdatas = [];
        item.Stock = [];
        mommaterial.push(item.mommaterial + item.specification);
        selectlist2.forEach((item2, index2) => {
          specification2 = "φ" + item2.momdiameter + "×" + item2.momwallthickness; //规格
          if (item.specification == specification2 && item.mommaterial == item2.mommaterial) {

            item.formdatas.push({
              plmname: item2.plmname,
              cid: item2.id,
              momJobNumber: item.jobnumber,
              momComponentDrawingNo: item.partsdrawingnumber,
              momComponentOrderId: item.partorderplanid,
              mommaterial: item2.mommaterial,
              partsdrawingnumber: item2.componentdrawingnumber,
              partsdrawingname: item2.componentdrawingname,  //零件名称
              specification: "φ" + item2.momdiameter + "×" + item2.momwallthickness,
              materialrate: "",
              qty: item2.qty,    //需求数量
              momcuttingsize: item2.len,   //下料尺寸
              cutquantity: "",
              Scr_draw_number: item2.tubepaneldrawingno,   //管屏图号
              Com_draw_number: item2.partsdrawingnumber,
              Parent_node: item2.parentdrawingnumber,
              unweldablearea: item2.unweldablearea,  //不可拼区域
              blankinglength: item2.len, //落料长度
              developedlength: "2000", // 最大焊口
              zjlxh: item2.zjlxh,
              cube_no: Number(item2.zjlxh) - Number(item2.parentzjlxh),
              leftslopeform: "",
              leftslopecorner: "",
              rightslopeform: "",
              rightslopecorner: "",
            });
          }
        });
        item.is_show = true,   //展开收起
          item.materialrate = "99.25"; //原材料利用率
        // item.materialrate = item.materialrate; //原材料利用率
        item.bkpcd = "3500"; //短小料排料边界
        item.dkyl = '5'
        momjobnumbers.push(item.jobnumber);
        mompartsdrawingnumbers.push(item.partsdrawingnumber);
        arrlist.push(item);
      });
      let show = false;
      let mommaterial2 = Array.from(new Set(mommaterial));
      mommaterial2.forEach((item) => {
        arrlist.forEach((item2) => {
          let mommaterial = item2.mommaterial + "φ" + item2.momdiameter + "×" + item2.momwallthickness;
          if (mommaterial == item && show == false) {
            arrlist2.push(item2);
            show = true;
          }
        });
        show = false;
      });
      this.arrlist = arrlist2;
      if (yuancail_data.length > 0) {
        arrlist.forEach(item => {
          yuancail_data.forEach(items => {
            // 规格匹配：支持多种格式（×、x、X、*）
            const itemSpec1 = item.mommaterial + item.momdiameter + '×' + item.momwallthickness
            const itemSpec2 = item.mommaterial + item.momdiameter + 'x' + item.momwallthickness
            const dbSpec = items.mommaterialquality + items.momspecifications
            if (itemSpec1 == dbSpec || itemSpec2 == dbSpec) {
              item.Stock.push({
                stock_length: items.momlength,
                stock_demand: items.momrootnumber,
                Is_Must: items.momisuse,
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
      this.displayshow = false
      this.$emit("update:visible1", false);
      // Tool.resetFrom(this.addFrom);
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
    // 计算供料比方法
    methodofcalculation() {
      this.arrlist.forEach(item => {
        item.Feedratio = 0 //供料比小于99.25%时显示绿色小圆标识，大于时显示红色（提示需加料）
        item.counts = 0  //零件总长总长度
        item.Stocknum = 0 //原材料总长度
        item.formdatas.forEach(items => {
          item.counts += Number(items.momcuttingsize) * Number(items.qty)
        })
        item.Stock.forEach(item2 => {
          item.Stocknum += Number(item2.stock_length) * Number(item2.stock_demand)
        })
        item.Feedratio = ((item.counts / item.Stocknum) * 100).toFixed(2)
      })
    },
    //预览
    save(e) {
      this.methodofcalculation()
      let [gonghao, bjth] = [[], []]
      for (let index = 0; index < this.arrlist.length; index++) {
        gonghao.push(this.arrlist[index].jobnumber)
        bjth.push(this.arrlist[index].partsdrawingnumber)
        if (this.arrlist[index].Stock.length == 0) {
          this.$notify.error({ title: '温馨提示', message: '分组' + (index + 1) + '的原材料数据为空，不能进行排料！' }); return
        }
      }
      this.gonghao = Array.from(new Set(gonghao));
      this.bjth = Array.from(new Set(bjth));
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
          "id": window.localStorage.getItem("mompljlbid"),
          data: [],
        },
      };
      let [Stocklength, materialratelist, materialratelistleng, bkpcd, bkpcdshow, dkylshow] = [true, [], true, [], true, true]
      this.arrlist.forEach((item, index) => {
        if (item.issubmit != 1) {
          if (item.materialrate == "") {
            Stocklength = false
            materialratelistleng = false;
            materialratelist.push("材质分组" + Number(index + 1));
            return;
          }
          if (!item.bkpcd) {
            Stocklength = false
            bkpcdshow = false;
            bkpcd.push("材质分组" + Number(index + 1));
            return;
          }
          if (!item.dkyl) {
            Stocklength = false
            dkylshow = false;
            bkpcd.push("材质分组" + Number(index + 1));
            return;
          }
          if (Stocklength == true) {
            let [Pipe, Stock] = [[], []]
            formdata.input.data.push({
              NestParam: { BladeMargin: item.dkyl },
              material: item.mommaterial,
              specifications: 'φ' + item.specification,
              Target_Util_Rate: item.materialrate,
              Comp: item.partsdrawingnumber,
              JobNum: item.jobnumber,
              Pipe: Pipe,
              Stock: Stock,
            });
            item.formdatas.forEach((items, index2) => {
              if (item.mommaterial == items.mommaterial) {
                if (items.unweldablearea) {
                  items.unweldablearea2 = items.unweldablearea.split('],')
                  items.unweldableareadata = []
                  items.unweldableareadatalist = []
                  items.unweldablearea2.forEach((item6, index6) => {
                    if (items.unweldablearea2.length - 1 != index6) {
                      item6 = item6 + ']'
                    }
                    items.unweldableareadata.push(item6)
                  })
                  items.unweldableareadatalist = items.unweldableareadata.map(item7 => JSON.parse(item7));
                } else {
                  // items.unweldablearea=[]
                  items.unweldableareadata = []
                  items.unweldableareadatalist = []
                }
                Pipe.push({
                  "figure_number": items.Parent_node,
                  "jlxh": items.zjlxh,
                  "cube_no": items.cube_no,
                  "Com_draw_number": items.Com_draw_number,  //部件图号
                  "Parent_node": items.partsdrawingnumber,
                  "Scr_draw_number": items.Scr_draw_number,   //管屏图号
                  "pipe_length": items.blankinglength,  //落料长度
                  "pipe_demand": items.qty,  //需求数量
                  "Max_Weldingjoint_Number": items.developedlength, //最大焊口
                  "Unweldable_Area": items.unweldableareadatalist   //不可拼区域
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
        }
      });
      // console.log('formdatas', this.formdatas)
      // if (materialratelistleng == false ) {
      //     this.$notify.error({  title: '温馨提示', message: materialratelist+'原材料利用率不能为空！'});
      //     return;
      // }else 
      if (bkpcdshow == false) {
        this.$notify.error({ title: '温馨提示', message: bkpcd + '短小料排料边界不能为空！' });
        return;
      } else if (dkylshow == false) {
        this.$notify.error({ title: '温馨提示', message: bkpcd + '刀口余量不能为空！' });
        return;
      } else {
        if (e == 1) {
          this.displayshow = true; return
        }
        let materialVo = {
          materialsDischarger: [],
          layoutDetailses: [],
          materialDischargeRecord: {},
        };
        // 原材料利用率数据  切法数量数据
        let [momMaterialRate, momDischarger, partorderplanid, rowlength, Stocktotal] = [[], [], [], 0, 0]
        this.arrlist.forEach((item) => {
          momMaterialRate.push(item.mommaterial + '/' + item.momdiameter + 'x' + item.momwallthickness + ':' + item.materialrate);
          if (item.issubmit != 1) {
            item.rowlength = 0
            item.rowtotal = 0
            // momMaterialRate.push(item.mommaterial + '/' + item.momdiameter + 'x' + item.momwallthickness + ':' + item.materialrate);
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
                momoutsidediameter: item.momdiameter,   //外径
                momwallthickness: item.momwallthickness,  //壁厚
                mommaterialrate: item.materialrate,  //原材料利用率
                momcomponentorderid: item.partorderplanid,  //部件计划id
                mompartsdrawingnumber: item3.momComponentDrawingNo,  //部件图号
                momcuttingsize: item3.momcuttingsize,
                mommaterialclasses: item.plmname
              });
            });
            item.Stock.forEach(element => {
              item.Stocktotal = 0
              element.rowtotal = 0
            });
          }
        });
        for (let index = 0; index < this.arrlist.length; index++) {
           let item=this.arrlist[index]
          if (this.arrlist[index].issubmit != 1) {
            for (let index3 = 0; index3 < item.Stock.length; index3++) {
              item.Stocktotal += Number(item.Stock[index3].stock_demand)
              item.Stock[index3].rowtotal += Number(Number(item.Stock[index3].stock_demand) * Number(item.Stock[index3].stock_length))
              item.rowtotal += item.Stock[index3].rowtotal
            }
            for (let index2 = 0; index2 < item.formdatas.length; index2++) {
              //生产需求数量汇总
              item.rowlength += Number(item.formdatas[index2].qty) 
              //汇总原材料列表的 长度*数量
              item.formdatas[index2].rowlength = Number(item.formdatas[index2].qty) * Number(item.formdatas[index2].blankinglength)
              // console.log(Number(item.formdatas[index2].rowlength) + Number(item.dkyl) * (Number(item.rowlength) - 1 - Number(item.Stocktotal)) , item.rowtotal)
            //  原材料长度*数量的总数+刀口余量*生产需求数量汇总-1-原材料数量总数>生产订单需求总数
              if (Number(item.formdatas[index2].rowlength) + Number(item.dkyl) * (Number(item.rowlength) - 1 - Number(item.Stocktotal)) > item.rowtotal) {
                this.$message.error({ title: '错误', message: '分组' + Number(index + 1) + '原材料输入不足，请增加原材料后重新进行排料' }); return
              }
            }
          }

        }
        this.Preview = true;
        //排料记录表数据
        let uniqueArray = Array.from(new Set(partorderplanid));
        materialVo.materialDischargeRecord.momComponentDrawingNo = this.mompartsdrawingnumbers.join(",");// 部件图号
        materialVo.materialDischargeRecord.momMaterialRate = momMaterialRate.join(",");// 材质/规格:利用率
        materialVo.materialDischargeRecord.momJobNumber = this.momjobnumbers.join(",");// 工号
        materialVo.materialDischargeRecord.id = window.localStorage.getItem("mompljlbid");
        materialVo.materialDischargeRecord.momComponentOrderId = uniqueArray.join(","); //部件计划id
        this.materialVo = materialVo;
        this.formdatajson = formdata
        //  console.log(this.arrlist)
        // console.log(this.formdatajson)
        // console.log(this.materialVo)
      }
    },

    //保存排料记录
    async saveMaterialDischargeRecord(materialVo, show) {
      this.$Loading.service();
      this.Previewdisabled = true
      // 传输排料软件接口
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/getDisasmResult", JSON.stringify(this.formdatas)).then((res) => {
        // console.log('传输排料软件接口',res);
        let loadingInstance = this.$Loading.service();
        this.$nextTick(() => { loadingInstance.close(); });
        if (res.status == 200) {

          this.$message({ message: '数据已成功传输到排料软件！', type: 'success' });
          // this.problem_show = true;
          this.disabled = false
          this.problemList = res.data
          // 传输给后端接口的数据
          this.$http.post("/api/dgmompt/dgmomgl/v1.0/Material/saveDischargeRecord", JSON.stringify(materialVo)).then((res) => {
          });
          setTimeout(() => {
            this.cancellationclose()
            this.Previewdisabled = false
          }, 500);
        } else {
          this.$notify.error({ title: '错误', message: res.info });
        }
      });
    },
  },
  computed: {},
  //周期================
  created() {
    this.uuid = this.uuidfun();
  },
  mounted() {
  },
  destroy() { },
};
</script>
<style>
.header_titles>span:nth-child(1) {
  font-weight: 600;
}

.header_titles {
  padding-right: 10px;
}

.is_show:hover {
  color: var(--color)
}

.is_show {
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

.modal_view>div {
  width: 33%;
  padding-bottom: 14px;
}

.formheader_form>div {
  display: flex;
  align-items: center;
}

.formheader_form {
  width: 100%;
  display: flex;
  align-items: center;
  padding: 10px 0;
}

.searchFrom_header>div>div {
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