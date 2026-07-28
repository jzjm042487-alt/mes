<template>
  <el-dialog v-model="visible" title="料单编制信息" width="90%" top="3vh" :before-close="reset">
    <el-divider style="margin: 0 0 10px 0;"></el-divider>
    <div class="nav">
      <ul class="fx-c-c nav-list">
        <li><b>项目名称：</b>{{ headData.momprojectname }}</li>
        <li><b>工号：</b>{{ headData.momjobnumber }}</li>
        <li><b>部件图号：</b>{{ headData.mompartsdrawingnumber }}</li>
        <li><b>部件名称：</b>{{ headData.mompartsdrawingname }}</li>
      </ul>

    </div>

    <div >
      <div class="tab-box">
        <div class="inp-box">
          <el-input v-model="headData.compNo.drawing" placeholder="管屏图号" class="w100" @keyup.enter.native="loadData">
            <template #append>
              <div @click="loadData" style="color:#409eff ;padding: 5px ;cursor: pointer;" class="fx-c-c"
              @keyup.enter.native="loadData">
                <el-icon>
                  <Search />
                </el-icon>
              </div>
            </template>
          </el-input>
        </div>
        <div class="fx btn-row fx-warp">
          <div class="batch-box" v-show="activeTab == 1">
            <!-- 材质规格、弯曲半径、孔组件编号  批量修改 -->
            <el-select v-model="batchForm.material" placeholder="材质规格" filterable
              value-key="id" class="w100">
              <el-option v-for="item in MaterialOpt" :key="item.id" :label="item.label" :value="item">
              </el-option>
            </el-select>
            <el-input v-model="batchForm.radius1" type="number" placeholder="弯曲半径1" class="w100"></el-input>
            <el-input v-model="batchForm.radius2" type="number" placeholder="弯曲半径2" class="w100"></el-input>
            <el-input v-model="batchForm.holeAssemblyNo" placeholder="孔组件编号" class="w100"></el-input>
            <el-button type="primary" @click="batchSetMaterial" style="color: #fff;" :color="__primary">批量修改</el-button>
          </div>
          <el-button type="primary" @click="openBorrowPart" style="color: #fff;" :color="__primary"
            v-show="activeTab !== 2">借 用</el-button>
          <el-button type="success" @click="saveData" :loading="saveLoading">保存数据</el-button>
        </div>
      </div>

      <div class="btn-box ">
        <el-radio-group v-model="activeTab" size="" @change="getData">
          <el-radio-button v-for="item in Tabs" :label="item.key" :value="item.key">
            {{ item.label }}
          </el-radio-button>
        </el-radio-group>
        <div class="fx btn-row fx-warp">
          <!-- 通用按钮 -->
           <!-- 弯管的导入导出 -->
          <el-button type="primary" @click="exportWg" icon="Download" v-show="activeTab === 1">导出弯管</el-button>
          <el-button type="primary" @click="importWg" icon="Upload" v-show="activeTab === 1">导入弯管</el-button>

          <el-button type="danger" @click="deleteRow" :disabled="editAble" style="margin-left: 12px;"
            icon="delete">删除行</el-button>
          <el-button type="primary" @click="copyRow" style="color: #fff;" :color="__primary" :disabled="copyAble"
            icon="DocumentCopy">复制行</el-button>
          <el-button type="primary" @click="addRow" icon="plus">新增行</el-button>
        </div>
      </div>
    </div>

    <!-- 自动焊 -->
    <div class="fx" style="height: 70vh;" v-show="activeTab === 0">
      <VTable :table-data="tableData" :columns="columnsInfo[0]" is-type="default" style="padding: 10px 0;"
        @selection-change="handleSelect" :is-pagination="paginationZdh" @handle-page-number="handlePageNumber">
        <template #comp_slot="{ row }">
          <span v-if="!row.source">{{ row.momcomponentdrawingno }}</span>
          <el-input clearable v-model="row.momcomponentdrawingno" v-else placeholder="零件图号"></el-input>
        </template>
        <template #momrequiredlength_slot="{ row }">
          <span v-if="!row.source">{{ row.momrequiredlength }}</span>
          <el-input clearable v-model="row.momrequiredlength" type="number" v-else placeholder="设计长度"
            @change="calculateUnfoldedLength(row)"></el-input>
        </template>
        <template #momrequirednumber_slot="{ row }">
          <span v-if="!row.source">{{ row.momrequirednumber }}</span>
          <el-input clearable v-model="row.momrequirednumber" type="number" placeholder="管子总数" v-else></el-input>
        </template>

        <template #momrequirednumberA_slot="{ row }">
          <span v-if="!row.source">{{ row.momsplicingscreenform }}</span>
          <el-input clearable v-model="row.momsplicingscreenform" placeholder="拼屏形式" v-else></el-input>
        </template>
        <template #momrequirednumberB_slot="{ row }">
          <span v-if="!row.source">{{ row.momscreennumber }}</span>
          <el-input clearable v-model="row.momscreennumber" type="number" placeholder="屏数" v-else></el-input>
        </template>
        <template #momrequirednumberC_slot="{ row }">
          <span v-if="!row.source">{{ row.momsplicingscreengroup }}</span>
          <el-input clearable v-model="row.momsplicingscreengroup" placeholder="拼屏组" v-else></el-input>
        </template>
        <template #momrequirednumberD_slot="{ row }">
          <span v-if="!row.source">{{ row.momsplicingscreenorder }}</span>
          <el-input clearable v-model="row.momsplicingscreenorder" placeholder="拼屏顺序" v-else></el-input>
        </template>

        <template #mombendingend_slot="{ row }">
          <span v-if="!row.source">{{ row.mombendingend }}</span>
          <el-select v-model="row.mombendingend" placeholder="请选择" v-else>
            <el-option label="上" value="上"></el-option>
            <el-option label="下" value="下"></el-option>
            <el-option label="左" value="左"></el-option>
            <el-option label="右" value="右"></el-option>
          </el-select>
        </template>
        <template #momisbending_slot="{ row }">
          <span v-if="!row.source">{{ row.momisbending }}</span>
          <el-input v-model="row.momisbending" placeholder="请输入" v-else></el-input>
        </template>
        <template #momdatumterminal_slot="{ row }">
          <span v-if="!row.source">{{ row.momdatumterminal }}</span>
          <el-select v-model="row.momdatumterminal" placeholder="请选择" v-else>
            <el-option label="左" value="左"></el-option>
            <el-option label="右" value="右"></el-option>
          </el-select>
        </template>
        <template #momslope_slot="{ row }">
          <span v-if="!row.source">{{ row.momslope }}</span>
          <el-input clearable v-model="row.momslope" placeholder="斜率" v-else></el-input>
        </template>
        <template #momsectiondistance_slot="{ row }">
          <span v-if="!row.source">{{ row.momsectiondistance }}</span>
          <el-input clearable v-model="row.momsectiondistance" type="number" placeholder="节距" v-else></el-input>
        </template>
        <template #momweldingposition1_slot="{ row }">
          <span v-if="!row.source">{{ row.momweldingposition1 }}</span>
          <el-input clearable v-model="row.momweldingposition1" type="number" placeholder="焊接左" v-else></el-input>
        </template>
        <template #momweldingposition2_slot="{ row }">
          <span v-if="!row.source">{{ row.momweldingposition2 }}</span>
          <el-input clearable v-model="row.momweldingposition2" type="number" placeholder="焊接右" v-else></el-input>
        </template>
        <template #momgascuttingform_slot="{ row }">
          <span v-if="!row.source">{{ row.momgascuttingform }}</span>
          <el-input clearable v-model="row.momgascuttingform" placeholder="气割形式" v-else></el-input>
        </template>
        <template #remark_slot="{ row }">
          <el-input v-model="row.momremark" placeholder="备注" clearable type="textarea"></el-input>
        </template>
      </VTable>
    </div>
    <!-- 弯管 -->
    <div class="fx" style="height: 70vh;" v-show="activeTab === 1">
      <VTable :table-data="tableData" :columns="columnsInfo[1]" is-type="radio" style="padding: 10px 0;"
        @selection-change="handleSelect" :is-pagination="paginationWg" @handle-page-number="handlePageNumber"
        :cell-class="isEditCell">
        <template #halffrontandback_slot="{ row }">
          <el-input clearable v-model="row.momhalffrontandback" placeholder="正反"></el-input>
        </template>

        <template #drawing_slot="{ row }">
          <el-select v-model="row.momtubepaneldrawingno" placeholder="选择管屏图号" size="small" filterable style="width: 100%;">
            <el-option v-for="item in partOpt" :key="item.id" :label="item.drawing" :value="item.drawing">
            </el-option>
          </el-select>
        </template>
        <template #comp_slot="{ row }">
          <el-input clearable v-model="row.momcomponentdrawingno" placeholder="零件图号"></el-input>
        </template>
        <template #wg_slot="{ row }">
          <el-input clearable v-model="row.mombenddrawingno" placeholder="弯管图号"></el-input>
        </template>
        <template #wg_slot2="{ row }">
          <el-input clearable v-model="row.mombenddrawingno2" placeholder="弯管图号2"></el-input>
        </template>
        <template #hole_slot="{ row }">
          <el-input clearable v-model="row.momholeassemblyno" placeholder="孔组件编号"></el-input>
        </template>
        <template #momrequirednumber_slot="{ row }">
          <el-input clearable v-model="row.momrequirednumber" type="number" placeholder="管子总数"
            @change="calculateMomElbowHeadNumber(row)"></el-input>
        </template>
        <template #wt_slot="{ row }">
          <el-input clearable v-model="row.momsingleelbowheadnumber" type="number" placeholder="单根弯头数"
            @change="calculateMomElbowHeadNumber(row)"></el-input>
        </template>
        <template #r1_slot="{ row }">
          <el-input clearable v-model="row.mombendingradiusr1" type="number" placeholder="弯曲半径1"></el-input>
        </template>
        <template #r2_slot="{ row }">
          <el-input clearable v-model="row.mombendingradiusr2" type="number" placeholder="弯曲半径2"></el-input>
        </template>
        <template #moml3length_slot="{ row }">
          <el-input clearable v-model="row.moml3length" type="number" placeholder="投影长"
          @change="calculateMomEndLengths(row)"></el-input>
        </template>
        <template #moml1length_slot="{ row }">
          <el-input clearable v-model="row.moml1length" type="number" placeholder="左孔距"
          @change="calculateMomEndLengths(row)"></el-input>
        </template>
        <template #momxlength_slot="{ row }">
          <el-input clearable v-model="row.momxlength" type="number" placeholder="中孔距"
          @change="calculateMomEndLengths(row)"></el-input>
        </template>
        <template #momzlength_slot="{ row }">
          <el-input clearable v-model="row.momzlength" type="number" placeholder="标准孔投影长1"
          @change="calculateMomEndLengths(row)"></el-input>
        </template>
        <template #moml2length_slot="{ row }">
          <el-input clearable v-model="row.moml2length" type="number" placeholder="标准孔投影长2"
          @change="calculateMomEndLengths(row)"></el-input>
        </template>
        <template #momstraightlength3_slot="{ row }">
          <el-input clearable v-model="row.momstraightlength3" type="number" placeholder="标准孔展开长1"
          @change="calculateMomEndLengths(row)"></el-input>
        </template>
        <template #momstraightlength4_slot="{ row }">
          <el-input clearable v-model="row.momstraightlength4" type="number" placeholder="标准孔展开长2"
          @change="calculateMomEndLengths(row)"></el-input>
        </template>
        <template #momstraightlength1_slot="{ row }">
          <el-input clearable v-model="row.momstraightlength1" type="number" placeholder="弯管投影长1"
          @change="calculateMomEndLengths(row)"></el-input>
        </template>
        <template #momstraightlength2_slot="{ row }">
          <el-input clearable v-model="row.momstraightlength2" type="number" placeholder="弯管投影长2"
          @change="calculateMomEndLengths(row)"></el-input>
        </template>

        <template #R_header="{  }">
          <div class="fx-b-c">
            <span></span>
            <span>右孔距</span>
            <span style="color: #777">（投影长-左孔距-中孔距）</span>
            <span></span>
          </div>
        </template>
        <template #A_header="{  }">
          <div style="border-bottom: 1px solid #cecece;" class="fx-b-c">
            <span></span>
            <span>A</span>
            <span style="color: #777">（左孔距-弯管投影长1/2）</span>
            <span></span>
          </div>
        </template>
        <template #B_header="{  }">
          <div style="border-bottom: 1px solid #cecece;" class="fx-b-c">
            <span></span>
            <span>B</span>
            <span style="color: #777">（右孔距-弯管投影长2/2）</span>
            <span></span>
          </div>
        </template>
        <template #C_header="{  }">
          <div style="border-bottom: 1px solid #cecece;" class="fx-b-c">
            <span></span>
            <span>C</span>
            <span style="color: #777">（中孔距-弯管投影长1/2-弯管投影长2/2）</span>
            <span></span>
          </div>
        </template>
        <template #T_header="{  }">
          <div style="border-bottom: 1px solid #cecece;" class="fx-b-c">
            <span></span>
            <span>展开长</span>
            <span style="color: #777">（投影长+标准孔展开长1-标准孔投影长1+标准孔展开长2-标准孔投影长2）</span>
            <span></span>
          </div>
        </template>
        <template #momlowerend_slot="{ row }">
          <el-input clearable v-model="row.momlowerend" placeholder="下(B)端"></el-input>
        </template>
        <template #material_slot="{ row }">
          <el-select v-model="row.material" placeholder="材质规格" size="small" filterable @change="setMaterial(row)"
            value-key="id">
            <el-option v-for="item in MaterialOpt" :key="item.id" :label="item.label" :value="item">
            </el-option>
          </el-select>
        </template>
        <template #momleftstraightlength_slot="{ row }">
          <el-input clearable v-model="row.momleftstraightlength" type="number" placeholder="余量左"
            @change="calculateBlankingLength(row)"></el-input>
        </template>
        <template #momrightstraightlength_slot="{ row }">
          <el-input clearable v-model="row.momrightstraightlength" type="number" placeholder="余量右"
            @change="calculateBlankingLength(row)"></el-input>
        </template>
        <template #momupperstraightlength_slot="{ row }">
          <el-input clearable v-model="row.momupperstraightlength" type="number" placeholder="余量上"
            @change="calculateBlankingLength(row)"></el-input>
        </template>
        <template #momlowerstraightlength_slot="{ row }">
          <el-input clearable v-model="row.momlowerstraightlength" type="number" placeholder="余量下"
            @change="calculateBlankingLength(row)"></el-input>
        </template>
        <template #momblankinglength_slot="{ row }">
          <el-input clearable v-model="row.momblankinglength" placeholder="落料长度（展开长+余量）"></el-input>
        </template>
        <template #zx_slot="{ row }">
          <el-input clearable v-model="row.momreorder" placeholder="转序"></el-input>
        </template>
        <template #zxnum_slot="{ row }">
          <el-input clearable v-model="row.momreordernumber" type="number" placeholder="转序数"></el-input>
        </template>
        <template #jt_slot="{ row }">
          <div v-if="row.momschematicno">
            <el-button type="primary" @click="lookJt(row)" link>
              {{ row.momschematicno }}
            </el-button>
            <el-button type="danger" @click="removeJt(row)" link>
              清空
            </el-button>
          </div>
          <el-button type="primary" @click="addJt(row)" link v-else>
            添加简图
          </el-button>
        </template>
        <!-- 备注 -->
        <template #remark_slot="{ row }">
          <el-input v-model="row.momremark" placeholder="备注" clearable type="textarea"></el-input>
        </template>
      </VTable>
    </div>
    <!-- 备料 -->
    <div class="fx" style="height: 70vh;" v-show="activeTab === 2">
      <VTable :table-data="tableData" :columns="columnsInfo[2]" is-type="default" style="padding: 10px 0;"
        @selection-change="handleSelect" :is-pagination="paginationBl" @handle-page-number="handlePageNumber"
        :cell-class="cellClass">
        <!-- 备料 -->
        <template #comp_slot="{ row }">
          <span v-if="!row.source">{{ row.momcomponentdrawingno }}</span>
          <el-select v-model="row.momcomponentdrawingno" v-else placeholder="选择零件图号" size="small" filterable style="width: 100%;">
            <el-option v-for="item in partOpt" :key="item.id" :label="item.drawing" :value="item.drawing">
            </el-option>
          </el-select>
        </template>
        <template #momdesignnumber_slot="{ row }">
          <span v-if="!row.source">{{ row.momdesignnumber }}</span>
          <el-input clearable v-model="row.momdesignnumber" type="number" v-else placeholder="数量"></el-input>
        </template>
        <template #material_slot="{ row }">
          <span v-if="!row.source">{{ row.material?.label }}</span>
          <el-select v-model="row.material" placeholder="材质规格" size="small" filterable @change="setMaterial(row)"
            value-key="id" v-else>
            <el-option v-for="item in MaterialOpt" :key="item.id" :label="item.label" :value="item">
            </el-option>
          </el-select>
        </template>
        <template #momdesignlength_slot="{ row }">
          <span v-if="!row.source">{{ row.momdesignlength }}</span>
          <el-input clearable v-model="row.momdesignlength" type="number" v-else placeholder="设计长"
            @change="calculateBlankingLengthForBl(row)"></el-input>
        </template>
        <template #momleftmargin_slot="{ row }">
          <span v-if="!row.source">{{ row.momleftmargin }}</span>
          <el-input clearable v-model="row.momleftmargin" type="number" v-else placeholder="余量左"
            @change="calculateBlankingLengthForBl(row)"></el-input>
        </template>
        <template #momrightmargin_slot="{ row }">
          <span v-if="!row.source">{{ row.momrightmargin }}</span>
          <el-input clearable v-model="row.momrightmargin" type="number" v-else placeholder="余量右"
            @change="calculateBlankingLengthForBl(row)"></el-input>
        </template>
        <template #momuppermargin_slot="{ row }">
          <span v-if="!row.source">{{ row.momuppermargin }}</span>
          <el-input clearable v-model="row.momuppermargin" type="number" v-else placeholder="余量上"
            @change="calculateBlankingLengthForBl(row)"></el-input>
        </template>
        <template #momlowermargin_slot="{ row }">
          <span v-if="!row.source">{{ row.momlowermargin }}</span>
          <el-input clearable v-model="row.momlowermargin" type="number" v-else placeholder="余量下"
            @change="calculateBlankingLengthForBl(row)"></el-input>
        </template>
        <template #momblankinglength_slot="{ row }">
          <span v-if="!row.source">{{ row.momblankinglength }}</span>
          <el-input clearable v-model="row.momblankinglength" v-else placeholder="落料长度"></el-input>
        </template>
        <template #zx_slot="{ row }">
          <span v-if="!row.source">{{ row.momconversionseq1 }}</span>
          <el-input clearable v-model="row.momconversionseq1" v-else placeholder="转序"></el-input>
        </template>
        <template #zxnum_slot="{ row }">
          <span v-if="!row.source">{{ row.momconversionseqnumber1 }}</span>
          <el-input clearable v-model="row.momconversionseqnumber1" type="number" v-else placeholder="转序数"></el-input>
        </template>
        <template #remark_slot="{ row }">
          <el-input v-model="row.momremark" placeholder="备注" clearable type="textarea"></el-input>
        </template>
      </VTable>
    </div>

    <template #footer>
      <div class="fx-c-c">
        <el-button type="" @click="visible = false">关闭</el-button>
      </div>
    </template>

    <WgDiagramList ref="DIAGRAMLIST" @submit="saveData"></WgDiagramList>
    <PartBorrow ref="PARTBORROW" @submit="borrowPart"></PartBorrow>
  </el-dialog>
</template>
<script lang='ts' setup>
import { $post } from '@/utils/request';
import { computed, reactive, ref } from 'vue';
import VTable from "@/components/table/index.vue";
import { deepClone, Theme } from "@/utils/tool";
import { ElMessage, ElMessageBox, ElNotification } from 'element-plus';
import { exportExcel, importExcel, ExcelColumn, CellStyleMap, CellFormulaMap } from "@/utils/exportExcel";
import WgDiagramList from "./WgDiagramList.vue"
import PartBorrow from "./PartBorrow.vue"
const __primary = Theme.primary;

// 接收父组件传递的零件图号列表
const props = defineProps<{
  partOptions?: any[];
}>();

// 如果没有传递零件图号列表，使用空数组
const partOpt = computed(() => props.partOptions || []);


/* ✨ 1.特殊属性 */

const editAble = computed(() => {
  return selections.value.length === 0 || selections.value.some((item) => item.source !== undefined && item.source != '1');
}); // 是否可编辑
const copyAble = computed(() => {
  return selections.value.length === 0
});// 是否可复制

const zdhRow = {
  "id": "",
  "version": null,
  "mompartorderplanid": "",
  "momjobnumber": "",
  "mompartdrawingno": "",
  "mompartdrawingname": "",
  "momcomponentdrawingno": "",

  "momrequiredlength": 0,
  "momrequirednumber": 1,
  "momsmallscreenform": null,
  "momsplicingscreenform": null,
  "momflatsteellength": null,
  "momweldlength": null,
  "momsectiondistance": 0,
  "momgascuttingform": "",
  "momsketchno": null,
  "momsketchid": null,
  "momisbending": null,
  "mommergelength": null,
  "momlsabandon": null,
  "momdatastate": null,
  "workshopid": null,
  "momcreateedit_createdby": null,
  "momcreateedit_createdon": null,
  "mombendingdirection": null,
  "momedgeflatsteel": null,
  "momreorder": null,
  "momreordernumber": null,
  "momcomponentid": "",
  "mompartname": "",
  "momsplicingscreengroup": null,
  "momsplicingscreenorder": null,
  "momheadflatsteel": null,
  "momtailflatsteel": null,
  "momscreennumber": 0,
  "mommaterial": "",
  "momspecification": "",
  "momhandwelding": null,
  "momrightsectiondistance": null,
  "momremark": null,
  "momflatsteelbearing": null,
  "momflatsteelposition1": 0,
  "momflatsteelposition2": 0,
  "momweldingposition1": 0,
  "momweldingposition2": 0,
  "momslope": 0,
  "momassemblysketch": null,
  "momdatumterminal": "左",
  "mombendingend": "",
  "mommergematerials": null,
  "mommergenumber": null,
  "momby3": null,
  "momweldingattachmentid": null,
  "momassemblyattachmentid": null,
  "momassemblysketchid": null,
  "diagramfileup": null,
  "zpdiagramfileup": null,
  "momlinenumber": null,
  "momcolumnnumber": null,
  "momwallthickness": null,
  "momdiameter": null,
  "momlefttiltdirection": null,
  "momrighttiltdirection": null,
  "momholenumber": null,
  "source": 1,
}

const wgRow: Record<string, any> = {
  "id": "",
  "momcomponentdrawingno": "",
  "momtubepaneldrawingno": "",
  "mombenddrawingno": "",
  "mombenddrawingno2": "",
  "momrequirednumber": 1,
  "momelbowheadnumber": 1,
  "momrequiredlength": 0,
  "momleftstraightlength": 0,
  "momrightstraightlength": 0,
  "momupperstraightlength": 0,
  "momlowerstraightlength": 0,
  "momsingleelbowheadnumber": 0,
  "momblankinglength": 0,
  "momstraightlength1": 0,
  "momstraightlength2": 0,
  "momstraightlength3": 0,
  "momstraightlength4": 0,
  "momreorder": "",
  "momreordernumber": 0,
  "momwgattachmentid": "",
  "mombendingradiusr1": 0,
  "mombendingradiusr2": 0,
  "momunfoldedlength": 0,
  "mommaterial": "",
  "momdiameter": "",
  "momwallthickness": "",
  "moml3length": 0,
  "moml1length": 0,
  "momxlength": 0,
  "momylength": 0,
  "momzlength": 0,
  "moml2length": 0,
  "momupperend": 0,
  "momlowerend": 0,
  "momcend": 0,
  "material": null,
  "momhalffrontandback": "",
  "momremark": "",
  "source": 1,
}

const blRow = {
  "id": "",
  "version": null,
  "mompartorderplanid": "",
  "momjobnumber": "",
  "mompartdrawingno": "",
  "mompartdrawingname": null,
  "material": null, // 材质规格
  "mommaterial": "",
  "momspecification": "",
  "mommanustandard": null,
  "momgroup1": null,
  "momgroup2": null,
  "momgroup3": null,
  "momstandby1": null,
  "momstandby2": null,
  "momstandby3": null,
  "momcomponentdrawingno": "",
  "momholeassemblyno": null,
  "momdesignlength": 0,
  "momdesignnumber": 1,
  "momchamfer": null,
  "momobverse": null,
  "momreverse": null,
  "momblankinglength": 0,
  "momleftmargin": 0,
  "momrightmargin": 0,
  "momuppermargin": 0,
  "momlowermargin": 0,
  "momconversionseq1": null,
  "momconversionseqnumber1": null,
  "momconversionseq2": null,
  "momconversionseqnumber2": null,
  "momlayoutednumber": null,
  "mommergelength": null,
  "momlsabandon": "0",
  "momdatastate": "0",
  "workshopid": null,
  "momcreateedit_createdby": "",
  "momcreateedit_createdon": null,
  "rn": null,
  "momby1": null,
  "length": null,
  "momcomponentid": "",
  "mompartname": "",
  "mommergeblanking": null,
  "momcomponentlength": null,
  "mommergenumber": null,
  "mombuttjoint": null,
  "momremark": null,
  "changenumber": null,
  "momwallthickness": null,
  "momdiameter": null,
  "source": 1,
};

const DIAGRAMLIST = ref();
const PARTBORROW = ref();

/* ✨ 2.变量声明 */
const visible = ref(false);
const activeTab = ref<number>(0);
const activeKey = computed(() => {
  return activeTab.value === 0 ? 'zdhList' : activeTab.value === 1 ? 'wgList' : 'blList';
});
const MaterialOpt = ref<any[]>([]);

const saveLoading = ref(false);
// 头部信息
const headData = reactive({
  id: "",
  ssbjid: "",
  momprojectname: '',
  momjobnumber: '',
  mompartorderplanid: '', // 部件计划id
  mompartsdrawingnumber: '',
  mompartsdrawingname: '',
  compNo: { id: "", drawing: "" }, //图号
  num: 1, //绘制数量
  momqty: 0,// 设计数量
})

const Tabs = [
  {
    key: 0,
    label: '自动焊'
  },
  {
    key: 1,
    label: '弯 管'
  },
  {
    key: 2,
    label: '备 料'
  },
]

const dataCache = reactive<{ blList: any[], zdhList: any[], wgList: any[] }>({ blList: [], zdhList: [], wgList: [] });
// 选中项
const selections = ref<any[]>([]);
const tableData = ref<any[]>([]);
// 字段信息
const columnsInfo = [
  // 自动焊
  [{
    prop: "momcomponentdrawingno",
    label: "零件图号",
    width: 166,
    slot: "comp_slot",
  }, {
    prop: "momrequiredlength",
    label: "长度",
    slot: "momrequiredlength_slot"
  }, {
    prop: "momrequirednumber",
    label: "管子总数",
    slot: "momrequirednumber_slot"
  }, {
    prop: "momsplicingscreenform",
    label: "拼屏形式",
    slot: "momrequirednumberA_slot"
  }, {
    prop: "momscreennumber",
    label: "屏数",
    slot: "momrequirednumberB_slot"
  }, {
    prop: "momsplicingscreengroup",
    label: "拼屏组",
    slot: "momrequirednumberC_slot"
  }, {
    prop: "momsplicingscreenorder",
    label: "拼屏顺序",
    slot: "momrequirednumberD_slot"
  }, {
    prop: "mombendingend",
    label: "成排弯端",
    slot: "mombendingend_slot"
  }, {
    prop: "momisbending",
    label: "成排弯R",
    slot: "momisbending_slot"
  }, {
    prop: "momdatumterminal",
    label: "基准端",
    slot: "momdatumterminal_slot"
  }, {
    prop: "momslope",
    label: "斜率",
    slot: "momslope_slot"
  }, {
    prop: "momsectiondistance",
    label: "节距",
    slot: "momsectiondistance_slot"
  }, {
    prop: "momweldingposition1",
    label: "焊接左",
    slot: "momweldingposition1_slot"
  }, {
    prop: "momweldingposition2",
    label: "焊接右",
    slot: "momweldingposition2_slot"
  }, {
    prop: "momgascuttingform",
    label: "气割形式",
    slot: "momgascuttingform_slot"
  }, {
    prop: "-",
    label: "焊接简图",
  }, {
    prop: "momremark",
    label: "备注",
    slot: "remark_slot"
  },],
  // 弯管
  [{
    prop: "momtubepaneldrawingno",
    label: "管屏图号",
    slot: "drawing_slot",
    fixed: "left",
  }, {
    prop: "momcomponentdrawingno",
    label: "零件图号",
    slot: "comp_slot",
    fixed: "left",
  }, {
    prop: "mombenddrawingno",
    label: "弯管图号",
    slot: "wg_slot",
    fixed: "left",
  }, {
    prop: "mombenddrawingno2",
    label: "弯管图号2",
    slot: "wg_slot2",
    fixed: "left",
  }, {
    prop: "momholeassemblyno",
    label: "孔组件编号",
    slot: "hole_slot",
    sort: true,
    fixed: "left",
    width: 120,
  }, {
    prop: "momrequirednumber",
    label: "管子总数",
    slot: "momrequirednumber_slot"
  }, {
    prop: "momsingleelbowheadnumber",
    label: "单根弯头数",
    slot: "wt_slot"
  }, {
    prop: "mombendingradiusr1",
    label: "弯曲半径1",
    slot: "r1_slot"
  }, {
    prop: "mombendingradiusr2",
    label: "弯曲半径2",
    slot: "r2_slot"
  },  {
    prop: "moml3length",
    label: "投影长",
    slot: "moml3length_slot"
  }, {
    prop: "moml1length",
    label: "左孔距",
    slot: "moml1length_slot"
  }, {
    prop: "momxlength",
    label: "中孔距",
    slot: "momxlength_slot"
  }, {
    prop: "momstraightlength1",
    label: "弯管投影长1",
    slot: "momstraightlength1_slot"
  }, {
    prop: "momstraightlength2",
    label: "弯管投影长2",
    slot: "momstraightlength2_slot"
  }, {
    prop: "momzlength",
    label: "标准孔投影长1",
    slot: "momzlength_slot"
  }, {
    prop: "moml2length",
    label: "标准孔投影长2",
    slot: "moml2length_slot"
  }, {
    prop: "momstraightlength3",
    label: "标准孔展开长1",
    slot: "momstraightlength3_slot"
  }, {
    prop: "momstraightlength4",
    label: "标准孔展开长2",
    slot: "momstraightlength4_slot"
  }, {
    prop: "material",
    label: "材质规格",
    slot: "material_slot",
    width: 176,
  }, {
    prop: "momhalffrontandback",
    label: "正反",
    slot: "halffrontandback_slot",
  }, {
    prop: "momleftstraightlength",
    label: "余量左",
    slot: "momleftstraightlength_slot"
  }, {
    prop: "momrightstraightlength",
    label: "余量右",
    slot: "momrightstraightlength_slot"
  }, {
    prop: "momupperstraightlength",
    label: "余量上",
    slot: "momupperstraightlength_slot"
  }, {
    prop: "momlowerstraightlength",
    label: "余量下",
    slot: "momlowerstraightlength_slot"
  }, {
    prop: "momreorder",
    label: "转序",
    slot: "zx_slot"
  }, {
    prop: "momreordernumber",
    label: "转序数",
    slot: "zxnum_slot"
  }, {
    prop: "momwgattachmentid",
    label: "简图",
    slot: "jt_slot",
  }, {
    prop: "momremark",
    label: "备注",
    slot: "remark_slot"
  }, {
    prop: "momelbowheadnumber",
    label: "总弯头数",
  }, {
    prop: "momylength",
    label: "右孔距",
    header: "R_header",
    width:240,
  }, {
    prop: "momupperend",
    label: "A端",
    header: "A_header",
    width:200,
  }, {
    prop: "momlowerend",
    label: "B端",
    header: "B_header",
    width:200,
  }, {
    prop: "momcend",
    label: "C端",
    header: "C_header",
    width:280,
  },  {
    prop: "momunfoldedlength",
    label: "展开长度",
    header: "T_header",
    width: 520,
  }, {
    prop: "momblankinglength",
    label: "落料长度（展开长+余量）",
    width:240,
  },],
  // 备料
  [{
    prop: "momcomponentdrawingno",
    label: "零件图号",
    slot: "comp_slot"
  }, {
    prop: "mommaterial",
    label: "材质规格",
    slot: "material_slot",
    width: 176,
  }, {
    prop: "momdesignnumber",
    label: "数量",
    slot: "momdesignnumber_slot"
  }, {
    prop: "momdesignlength",
    label: "设计长度",
    slot: "momdesignlength_slot"
  }, {
    prop: "-",
    label: "倒角",
  }, {
    prop: "momleftmargin",
    label: "余量左",
    slot: "momleftmargin_slot"
  }, {
    prop: "momrightmargin",
    label: "余量右",
    slot: "momrightmargin_slot"
  }, {
    prop: "momuppermargin",
    label: "余量上",
    slot: "momuppermargin_slot"
  }, {
    prop: "momlowermargin",
    label: "余量下",
    slot: "momlowermargin_slot"
  }, {
    prop: "momblankinglength",
    label: "落料长度",
    slot: "momblankinglength_slot"
  }, {
    prop: "momconversionseq1",
    label: "转序",
    slot: "zx_slot"
  }, {
    prop: "momconversionseqnumber1",
    label: "转序数",
    slot: "zxnum_slot"
  }, {
    prop: "momremark",
    label: "备注",
    slot: "remark_slot"
  },]
]
// 分页器 - 备料
const paginationBl = reactive({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [20, 30, 50, 100],
  total: 0,
})

// 分页器 - 自动焊
const paginationZdh = reactive({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [20, 30, 50, 100],
  total: 0,
})

// 分页器 - 弯管
const paginationWg = reactive({
  pageNumber: 1,
  pageSize: 20,
  pageSizeOptions: [20, 30, 50, 100],
  total: 0,
})

// 根据当前激活的标签获取对应的分页变量
const getCurrentPagination = () => {
  switch (activeTab.value) {
    case 0: return paginationZdh;
    case 1: return paginationWg;
    case 2: return paginationBl;
    default: return paginationBl;
  }
}

// 处理分页变化
const handlePageNumber = () => {
  const pagination = getCurrentPagination();
  const val = pagination.pageNumber;
  tableData.value = dataCache[activeKey.value].slice((val - 1) * pagination.pageSize, val * pagination.pageSize);
}

/* ✨ 3.函数声明 */

// 非计算字段（需要浅黄色背景）
const editableFields = [
  'momtubepaneldrawingno', 'momcomponentdrawingno', 'mombenddrawingno', 'mombenddrawingno2',
  'momholeassemblyno', 'momrequirednumber', 'momsingleelbowheadnumber',
  'mombendingradiusr1', 'mombendingradiusr2', 'moml3length', 'moml1length', 'momxlength',
  'momstraightlength1', 'momstraightlength2', 'momzlength', 'moml2length',
  'momstraightlength3', 'momstraightlength4', 'materialLabel', 'momhalffrontandback',
  'momleftstraightlength', 'momrightstraightlength', 'momupperstraightlength', 'momlowerstraightlength',
  'momreorder', 'momreordernumber', 'momremark', 'momschematicno'
];
const isEditCell = ({row, column, cellValue, index}: {row: any, column: any, cellValue: any, index: number}) => {
  
  if (editableFields.includes(column.property)) {
    return 'bg-orange';
  }
  return '';
};

// 弯管导出
async function exportWg() {
  // 弯管表格的列配置（列索引从1开始）
  // 列顺序：管屏图号(1)、零件图号(2)、弯管图号(3)、弯管图号2(4)、孔组件编号(5)、管子总数(6)、单根弯头数(7)、总弯头数(8)、弯曲半径1(9)、弯曲半径2(10)、
  // 投影长(11)、左孔距(12)、中孔距(13)、右孔距(14)、弯管投影长1(15)、弯管投影长2(16)、A端(17)、B端(18)、C端(19)、标准孔投影长1(20)、
  // 标准孔投影长2(21)、标准孔展开长1(22)、标准孔展开长2(23)、展开长度(24)、材质规格(25)、正反(26)、余量左(27)、余量右(28)、余量上(29)、余量下(30)、
  // 落料长度(31)、转序(32)、转序数(33)、备注(34)、简图编号(35)
  const columns: ExcelColumn[] = [
    { header: '管屏图号', key: 'momtubepaneldrawingno', width: 18 },
    { header: '零件图号', key: 'momcomponentdrawingno', width: 18 },
    { header: '弯管图号', key: 'mombenddrawingno', width: 18 },
    { header: '弯管图号2', key: 'mombenddrawingno2', width: 18 },
    { header: '孔组件编号', key: 'momholeassemblyno', width: 15 },
    { header: '管子总数', key: 'momrequirednumber', width: 12 },
    { header: '单根弯头数', key: 'momsingleelbowheadnumber', width: 12 },
    { header: '总弯头数', key: 'momelbowheadnumber', width: 12 },
    { header: '弯曲半径1', key: 'mombendingradiusr1', width: 12 },
    { header: '弯曲半径2', key: 'mombendingradiusr2', width: 12 },
    { header: '投影长', key: 'moml3length', width: 12 },
    { header: '左孔距', key: 'moml1length', width: 12 },
    { header: '中孔距', key: 'momxlength', width: 12 },
    { header: '右孔距', key: 'momylength', width: 12 },
    { header: '弯管投影长1', key: 'momstraightlength1', width: 14 },
    { header: '弯管投影长2', key: 'momstraightlength2', width: 14 },
    { header: 'A端', key: 'momupperend', width: 12 },
    { header: 'B端', key: 'momlowerend', width: 12 },
    { header: 'C端', key: 'momcend', width: 12 },
    { header: '标准孔投影长1', key: 'momzlength', width: 16 },
    { header: '标准孔投影长2', key: 'moml2length', width: 16 },
    { header: '标准孔展开长1', key: 'momstraightlength3', width: 16 },
    { header: '标准孔展开长2', key: 'momstraightlength4', width: 16 },
    { header: '展开长度', key: 'momunfoldedlength', width: 12 },
    { header: '材质规格', key: 'materialLabel', width: 25 },
    { header: '正反', key: 'momhalffrontandback', width: 10 },
    { header: '余量左', key: 'momleftstraightlength', width: 12 },
    { header: '余量右', key: 'momrightstraightlength', width: 12 },
    { header: '余量上', key: 'momupperstraightlength', width: 12 },
    { header: '余量下', key: 'momlowerstraightlength', width: 12 },
    { header: '落料长度', key: 'momblankinglength', width: 14 },
    { header: '转序', key: 'momreorder', width: 12 },
    { header: '转序数', key: 'momreordernumber', width: 12 },
    { header: '简图编号', key: 'momschematicno', width: 18 },
    { header: '备注', key: 'momremark', width: 20 },
  ];

  // 准备导出数据
  const exportData = dataCache.wgList.map((item: any) => {
    return {
      ...item,
      materialLabel: item.material?.label || '',
    };
  });

  // 构建单元格样式（计算值字段不加背景色）
  const cellStyles: CellStyleMap = {};
  editableFields.forEach(field => {
    cellStyles[field] = { bgColor: 'FFFFFFCC' }; // 浅黄色
  });

  // 计算字段公式配置（列索引从1开始）
  const cellFormulas: CellFormulaMap = {
    // 总弯头数 = 管子总数(6) * 单根弯头数(7)
    momelbowheadnumber: { formula: '={COL_6}*{COL_7}' },
    // 右孔距 = 投影长(11) - 左孔距(12) - 中孔距(13)
    momylength: { formula: '={COL_11}-{COL_12}-{COL_13}' },
    // A端 = 左孔距(12) - 弯管投影长1(15)/2
    momupperend: { formula: '={COL_12}-{COL_15}/2' },
    // B端 = 右孔距(14) - 弯管投影长2(16)/2
    momlowerend: { formula: '={COL_14}-{COL_16}/2' },
    // C端 = 中孔距(13) - 弯管投影长1(15)/2 - 弯管投影长2(16)/2
    momcend: { formula: '={COL_13}-{COL_15}/2-{COL_16}/2' },
    // 展开长度 = 投影长(11) + 标准孔展开长1(22) - 标准孔投影长1(20) + 标准孔展开长2(23) - 标准孔投影长2(21)
    momunfoldedlength: { formula: '={COL_11}+{COL_22}-{COL_20}+{COL_23}-{COL_21}' },
    // 落料长度 = 展开长度(24) + 余量左(27) + 余量右(28) + 余量上(29) + 余量下(30)
    momblankinglength: { formula: '={COL_24}+{COL_27}+{COL_28}+{COL_29}+{COL_30}' },
  };

  // 生成文件名
  const fileName = `弯管数据_${headData.mompartsdrawingnumber || 'export'}_${new Date().toLocaleDateString().replace(/\//g, '-')}`;

  await exportExcel({
    fileName,
    columns,
    data: exportData,
    sheetName: '弯管数据',
    cellStyles,
    cellFormulas,
  });
}

// 弯管导入
async function importWg() {
  // 创建文件输入
  const input = document.createElement('input');
  input.type = 'file';
  input.accept = '.xlsx,.xls';
  input.onchange = async (e: Event) => {
    const file = (e.target as HTMLInputElement).files?.[0];
    if (!file) return;

    try {
      // 弯管字段映射：字段名 -> Excel列索引（从0开始）
      const mappings = [
        { field: 'momtubepaneldrawingno', column: 0 },
        { field: 'momcomponentdrawingno', column: 1 },
        { field: 'mombenddrawingno', column: 2 },
        { field: 'mombenddrawingno2', column: 3 },
        { field: 'momholeassemblyno', column: 4 },
        { field: 'momrequirednumber', column: 5 },
        { field: 'momsingleelbowheadnumber', column: 6 },
        { field: 'momelbowheadnumber', column: 7 },
        { field: 'mombendingradiusr1', column: 8 },
        { field: 'mombendingradiusr2', column: 9 },
        { field: 'moml3length', column: 10 },
        { field: 'moml1length', column: 11 },
        { field: 'momxlength', column: 12 },
        { field: 'momylength', column: 13 },
        { field: 'momstraightlength1', column: 14 },
        { field: 'momstraightlength2', column: 15 },
        { field: 'momupperend', column: 16 },
        { field: 'momlowerend', column: 17 },
        { field: 'momcend', column: 18 },
        { field: 'momzlength', column: 19 },
        { field: 'moml2length', column: 20 },
        { field: 'momstraightlength3', column: 21 },
        { field: 'momstraightlength4', column: 22 },
        { field: 'momunfoldedlength', column: 23 },
        { field: 'materialLabel', column: 24 },
        { field: 'momhalffrontandback', column: 25 },
        { field: 'momleftstraightlength', column: 26 },
        { field: 'momrightstraightlength', column: 27 },
        { field: 'momupperstraightlength', column: 28 },
        { field: 'momlowerstraightlength', column: 29 },
        { field: 'momblankinglength', column: 30 },
        { field: 'momreorder', column: 31 },
        { field: 'momreordernumber', column: 32 },
        { field: 'momremark', column: 33 },
        { field: 'momschematicno', column: 34 },
      ];

      const importedData = await importExcel(file, {
        mappings,
        startRow: 1, // 跳过表头行
      });

      if (importedData.length === 0) {
        ElMessage.warning('导入数据为空');
        return;
      }

      // 处理导入的数据
      const processedData = importedData.map((row: any) => {
        const newRow = deepClone(wgRow);
        // 映射基本字段（包括简图编号）
        Object.keys(row).forEach((key) => {
          if (key !== 'materialLabel' && row[key] !== null && row[key] !== undefined) {
            (newRow as any)[key] = row[key];
          }
        });

        // 处理材质规格 - 根据导入的材质标签匹配
        const materialLabel = row.materialLabel;
        if (materialLabel) {
          const matchedMaterial = MaterialOpt.value.find((m: any) => m.label === materialLabel);
          if (matchedMaterial) {
            newRow.material = matchedMaterial;
            newRow.mommaterial = matchedMaterial.mommaterial;
            newRow.momdiameter = matchedMaterial.momdiameter;
            newRow.momwallthickness = matchedMaterial.momwallthickness;
          }
        }

        // 设置默认值
        newRow.source = 1;
        newRow.id = '';

        // 重新计算相关字段
        if (newRow.momrequirednumber && newRow.momsingleelbowheadnumber) {
          calculateMomElbowHeadNumber(newRow);
        }
        if (newRow.moml3length) {
          calculateMomEndLengths(newRow);
        }

        return newRow;
      });

      // 确认导入
      ElMessageBox.confirm(`确定要导入 ${processedData.length} 条弯管数据吗？`, '导入确认', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'info',
      }).then(() => {
        // 将导入的数据添加到列表
        dataCache.wgList.unshift(...processedData);
        // 更新分页并刷新表格
        paginationWg.total = dataCache.wgList.length;
        paginationWg.pageNumber = 1;
        handlePageNumber();
        ElMessage.success(`成功导入 ${processedData.length} 条数据`);
      }).catch(() => {});
    } catch (error) {
      console.error('导入失败:', error);
      ElMessage.error('导入失败，请检查文件格式是否正确');
    }
  };
  input.click();
}

// 加载数据
function getData(val: number) {
  if (val === 0) {
    // 自动焊分页
    paginationZdh.total = dataCache.zdhList.length;
    handlePageNumber();
    tableData.value.forEach((item) => { item.source = Number(item.source) });
  } else if (val === 1) {
    // 弯管分页
    paginationWg.total = dataCache.wgList.length;
    handlePageNumber();
    // 重新计算弯管的落料长度
    tableData.value.forEach((item) => {
      calculateBlankingLength(item);
    });
  } else if (val === 2) {
    // 备料分页
    paginationBl.total = dataCache.blList.length;
    handlePageNumber();
  }
}
function loadData() {
  return $post('/api/dgmompt/dgmomgl/v1.0/Material/queryBlankingSheet', {
    mompartorderplanid: headData.id,
    momcomponentdrawingno: headData.compNo.drawing,
    searchType: 1,
  }).then((res) => {
    if (res.data) {
      Object.assign(dataCache, res.data);
      dataCache.blList.forEach((v) => {
        const spec = v.momspecification.replace('φ', '').split('×');
        v.ssbjid = headData.ssbjid;
        v.source = Number(v.source);
        v.momjobnumber = headData.momjobnumber;
        v.mompartdrawingno = headData.mompartsdrawingnumber;
        // 如果momspecification 且 mommaterial 有值 就设置 material
        if (v.momspecification && v.mommaterial) {
          v.material = {
            mommaterial: v.mommaterial,
            momdiameter: spec[0],
            momwallthickness: spec[1],
            label: v.mommaterial + ' / ' + v.momspecification,
          }
        }
      });
      dataCache.wgList.forEach((v) => {
        const spec = v.momspecification.replace('φ', '').split('×');
        if (v.momspecification && v.mommaterial) {
          v.material = {
            mommaterial: v.mommaterial,
            momdiameter: spec[0],
            momwallthickness: spec[1],
            label: v.mommaterial + ' / ' + v.momspecification,
          }
        }
      });
      dataCache.wgList.sort((a, b) => a.momholeassemblyno?.localeCompare(b.momholeassemblyno, undefined, {numeric: true}));
      getData(activeTab.value);
    }
    visible.value = true;
  });
}
// 新增行
function addRow() {
  if (activeTab.value === 0) {
    zdhRow.mompartorderplanid = headData.id;
    zdhRow.momjobnumber = headData.momjobnumber;
    zdhRow.mompartdrawingno = headData.mompartsdrawingnumber;
    zdhRow.mompartdrawingname = headData.mompartsdrawingname;
    // 根据分页信息计算出插入位置
    const index = (paginationZdh.pageNumber - 1) * paginationZdh.pageSize;
    dataCache[activeKey.value].splice(index, 0, deepClone(zdhRow));
    getData(activeTab.value);
  } else if (activeTab.value === 1) {
    // 根据分页信息计算出插入位置
    const index = (paginationWg.pageNumber - 1) * paginationWg.pageSize;
    const newRow = deepClone(wgRow);
    if (headData.compNo.drawing) {
      newRow.momtubepaneldrawingno = headData.compNo.drawing;
    }
    dataCache[activeKey.value].splice(index, 0, newRow);
    getData(activeTab.value);
  } else {
    blRow.momjobnumber = headData.momjobnumber;
    blRow.mompartdrawingno = headData.mompartsdrawingnumber;
    // 根据分页信息计算出插入位置
    const index = (paginationBl.pageNumber - 1) * paginationBl.pageSize;
    dataCache[activeKey.value].splice(index, 0, deepClone(blRow));
    getData(activeTab.value);
  }
}
// 复制行
function copyRow() {
  const rows = deepClone(selections.value);
  rows.forEach((row) => {
    row.id = '';
    row.source = 1;
  });
  
  // 根据当前激活的标签获取对应的分页变量
  const pagination = getCurrentPagination();
  
  // 根据分页信息计算出插入位置
  const index = (pagination.pageNumber - 1) * pagination.pageSize;
  dataCache[activeKey.value].splice(index, 0, ...rows);
  getData(activeTab.value);
  
  ElMessage.success('数据已复制到当前页首行');
}
// 删除行
function deleteRow() {
  // let url = '';
  // switch (activeTab.value) {
  //   case 0:
  //     url = '/api/dgmompt/dgmomgl/v1.0/Material/deleteZdh';
  //     break;
  //   case 1:
  //     url = '/api/dgmompt/dgmomgl/v1.0/Material/deleteWg';
  //     break;
  //   case 2:
  //     url = '/api/dgmompt/dgmomgl/v1.0/Material/deleteZdh';
  //     break;
  //   default:
  //     break;
  // }
  if (activeTab.value === 1) {
    // 弯管删除    
    ElMessageBox.confirm('是否删除选中行？', '系统提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      // 没有id的项直接删除
      const notIdList = selections.value.filter((item) => !item.id);
      tableData.value = tableData.value.filter((item) => !notIdList.includes(item));
      dataCache.wgList = tableData.value;
      selections.value = selections.value.filter((item) => !!item.id);
      if (selections.value.length > 0) {
        $post("/api/dgmompt/dgmomgl/v1.0/Material/deleteWg", { ids: selections.value.map((item) => item.id).join(',') }).then(() => {
          ElMessage.success('删除成功');
          loadData();
        })
      }
    })
      .catch(() => { })
  } else if (activeTab.value === 2) {
    ElMessageBox.confirm('是否删除选中行？', '系统提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => { 
      // 没有id的项直接删除
      const notIdList = selections.value.filter((item) => !item.id);
      tableData.value = tableData.value.filter((item) => !notIdList.includes(item));
      dataCache.blList = tableData.value;
      selections.value = selections.value.filter((item) => !!item.id);
      if (selections.value.length > 0) {
        $post("/api/dgmompt/dgmomgl/v1.0/Material/deleteBl", { ids: selections.value.map((item) => item.id).join(',') }).then(() => {
          ElMessage.success('删除成功');
          loadData();
        })
      }
    })
  } else {
    dataCache[activeKey.value] = dataCache[activeKey.value].filter((item) => !selections.value.includes(item));
    getData(activeTab.value);
    ElMessage.success('数据从表格中移除，保存后生效');
  }
}

// 初始化  tab 自动展开的页签  initData 初始自动创建的数据
function init(row: any, tab?: number, initData: any[] = []) {
  const data = deepClone(row);
  Object.assign(headData, data);
  if (tab) {
    activeTab.value = tab;
  }
  getMaterial();
  loadData().then(() => {
    saveLoading.value = false;
    if (initData && initData.length > 0) {
      addRow();
      Object.assign(tableData.value[0], deepClone(initData[0]));
      // 如果是tab为1且kongType字段值为1的就把管子总数设置为0
      if (tab === 1 && initData[0].kongType === 1) {
        tableData.value[0].momtubenumber = 0;
      }
      tableData.value[0].id = ""; // 孔组件的弯管新增数据置空id
      tableData.value[0].source = 1; // 数据源设置为1
      // 弯管Tab计算各端长、右孔距、展开长度
      // if (tab === 1) {
      //   calculateMomEndLengths(tableData.value[0]);
      // } else {
      //   // 计算自动焊展开长度
      //   calculateZdhUnfoldedLength(tableData.value[0]);
      // }
    }
  });
}

// 初始化查看弯管
function initWg(row: any) { 
  const data = deepClone(row);
  Object.assign(headData, data);
  activeTab.value = 1;
  getMaterial();
  loadData().then(() => {
    saveLoading.value = false;
  })
}

// 保存
function saveData() {
  if (activeTab.value === 0) {
    const flag = tableData.value.some((item, index) => {
      const a = !validateData(item, index);
      return a; // 不通过的
    });
    if (!flag) {
      saveLoading.value = true;
      $post('/api/dgmompt/dgmomgl/v1.0/Material/addOnlineBlankingSheet', {
          ...dataCache,
          ssbjid: headData.ssbjid,
          mompartorderplanid: headData.id,
          zdhList: dataCache.zdhList.filter((item) => item.source != "0"),
          blList: dataCache.blList.filter((item) => item.source != "0"),
          momcomponentdrawingno: headData.compNo.drawing,
          source: 1,
        })
        .then((res) => {
          init(headData);
          ElMessage.success('保存成功,正在刷新数据');
        }).catch(() => {
          saveLoading.value = false;
        });
    }
  } else if (activeTab.value === 1) {
    const flag = tableData.value.some((item, index) => {
      if (item.material) {
        item.mommaterial = item.material.mommaterial; // 材质规格
        item.momdiameter = item.material.momdiameter;
        item.momwallthickness = item.material.momwallthickness;
      }
      const a = !validateData(item, index);
      return a; // 不通过的
    });
    if (!flag) {
      saveLoading.value = true;
      const body = {
        ssbjid: headData.ssbjid,
        mompartorderplanid: headData.id,
        momjobnumber: headData.momjobnumber,
        mompartdrawingno: headData.mompartsdrawingnumber,
        mompartdrawingname: headData.mompartsdrawingname,
        wgList: tableData.value.filter((item) => !item.id),
      }
      const arr = [];
      if (body.wgList.length > 0) {
        arr.push(
          $post('/api/dgmompt/dgmomgl/v1.0/Material/addOnlineWgData', body).then(() => {
            ElMessage.success('保存成功');
          })
        )
      }
      if (body.wgList.length !== tableData.value.length) {
        arr.push(
          $post('/api/dgmompt/dgmomgl/v1.0/Material/updateOnlineWgData', { ...body, wgList: tableData.value.filter((item) => item.id) })
          .then(() => {
            ElMessage.success('修改成功');
          })
        )
      }
      if (arr.length > 0) { 
        Promise.all(arr)
          .then((res) => {
            dataCache.wgList = [];
            loadData();
            saveLoading.value = false;
          }).catch(() => {
            saveLoading.value = false;
          });
      } else {
        saveLoading.value = false;
        ElMessage.success('保存成功');
      }
    }
  } else if (activeTab.value === 2) {
    const flag = dataCache.blList.some((item, index) => {
      item.momrequirednumber = item.designnumber;
      if (item.material) {
        item.mommaterial = item.material.mommaterial; // 材质规格
        item.momdiameter = item.material.momdiameter;
        item.momwallthickness = item.material.momwallthickness;
      }
      const a = !validateData(item, index);
      return a; // 不通过的
    });
    if (!flag) {
      saveLoading.value = true;
      const body = {
        ssbjid: headData.ssbjid,
        mompartorderplanid: headData.id,
        momjobnumber: headData.momjobnumber,
        mompartdrawingno: headData.mompartsdrawingnumber,
        mompartdrawingname: headData.mompartsdrawingname,
        blList: dataCache.blList.filter((item) => !item.id),
      }
      Promise.all([
        $post('/api/dgmompt/dgmomgl/v1.0/Material/addOnlineBlData', body), // 新增数据
        $post('/api/dgmompt/dgmomgl/v1.0/Material/updateOnlineBlData', {
          blList: dataCache.blList.filter((item) => item.id),
          mompartorderplanid: headData.id,
          ssbjid: headData.ssbjid,
        }), // 编辑数据
      ])
        .then((res) => {
          ElMessage.success('保存成功');
          dataCache.blList = [];
          loadData();
          saveLoading.value = false;
        }).catch(() => {
          saveLoading.value = false;
        });
    }
  }
}

// 查看简图
function lookJt(row:any) {
  if (activeTab.value !== 2) {
    DIAGRAMLIST.value && DIAGRAMLIST.value.init(row);
  }
}
// 添加简图
function addJt(row:any) {
  if (activeTab.value !== 2) {
    DIAGRAMLIST.value && DIAGRAMLIST.value.init(row);
  }
}
// 移除简图
function removeJt(row:any) {
  row.momschematicno = "";
  saveData();
}

// 部件借用
function borrowPart(data: any[]) {
  data.forEach((v) => {
    if (v.momspecification) {
      v.id = "";
      const spec = v.momspecification.replace('φ', '').split('×');
      v.source = 1;
      v.material = {
        mommaterial: v.mommaterial,
        momdiameter: spec[0],
        momwallthickness: spec[1],
        label: v.mommaterial + ' / ' + v.momspecification,
      }
    }
  })
  tableData.value.push(...data);
}

// 打开部件借用弹窗
function openBorrowPart() {
  PARTBORROW.value && PARTBORROW.value.init(headData, activeTab.value === 0 ? 2 : 0);
}

// 获取材质规格
const getMaterial = () => {
  $post('/api/dgmompt/dgmomgl/v1.0/Material/queryMaterialByConditions', {
    partdrawingno: headData.mompartsdrawingnumber,
  }).then((res: any) => {
    res.data.forEach((v: any) => {
      v.label = v.mommaterial + ' / φ' + v.momdiameter + "×" + v.momwallthickness;
    })
    MaterialOpt.value = res.data;
  })
}
/* ✨ 4.事件声明 */
const reset = () => {
  tableData.value = [];
  visible.value = false;
  activeTab.value = 0;
  selections.value = [];
  dataCache.blList = [];
  dataCache.zdhList = [];
  dataCache.wgList = [];
}

// 批量设置材质规格、弯曲半径、孔组件编号
const batchForm = reactive({
  material: null,
  radius1: "",
  radius2: "",
  holeAssemblyNo: "",
})
const batchSetMaterial = () => { 
  if (selections.value.length === 0) {
    ElMessage.warning('请选择要批量修改的行');
    return;
  }
  let material:any = batchForm.material;
  if (material !== null) {
    selections.value.forEach((item) => {
      item.material = material;
      item.mommaterial = material.mommaterial;
      item.momdiameter = material.momdiameter;
      item.momwallthickness = material.momwallthickness;
    })
  }
  if (batchForm.radius1) {
    selections.value.forEach((item) => {
      item.mombendingradiusr1 = batchForm.radius1;
    })
  }
  if (batchForm.radius2) {
    selections.value.forEach((item) => {
      item.mombendingradiusr2 = batchForm.radius2;
    })
  }
  if (batchForm.holeAssemblyNo) {
    selections.value.forEach((item) => {
      item.momholeassemblyno = batchForm.holeAssemblyNo;
    })
  }
  batchForm.material = null;
  batchForm.radius1 = "";
  batchForm.radius2 = "";
  batchForm.holeAssemblyNo = "";
}

// 设置材质规格
const setMaterial = (row: any) => {
  if (row.material) {
    row.mommaterial = row.material.mommaterial; // 材质
    row.momdiameter = row.material.momdiameter; // 外径
    row.momwallthickness = row.material.momwallthickness; // 壁厚
  }
}
const calculateUnfoldedLength = (row: any) => { 
  row.momunfoldedlength = row.momrequiredlength;
}
// （备料）计算落料长
const calculateBlankingLengthForBl = (row: any) => {
  row.momblankinglength = row.momdesignlength * 1 + row.momleftmargin * 1 + row.momrightmargin * 1 + row.momuppermargin * 1 + row.momlowermargin * 1;
}
// 计算总弯头数
const calculateMomElbowHeadNumber = (row: any) => {
  row.momelbowheadnumber = row.momrequirednumber * 1 * row.momsingleelbowheadnumber * 1;
}
// 通用数值转换函数，处理 null、空字符串等
const toNum = (val: any) => isNaN(val) || val === '' || val === null ? 0 : val * 1;
// 计算弯管各端长、右孔距、展开长度
const calculateMomEndLengths = (row: any) => {
  const touyingchang = toNum(row.moml3length); // 投影长
  const zuokongju = toNum(row.moml1length); // 左孔距
  const zhongkongju = toNum(row.momxlength); // 中孔距

  const touyingchangyi = toNum(row.momstraightlength1); // 弯管投影长一
  const touyingchanger = toNum(row.momstraightlength2); // 弯管投影长二
  const bztouyingchang = toNum(row.momzlength); // 标准孔投影长1
  const bzl2touyingchang = toNum(row.moml2length); // 标准孔投影长2
  const biaozhunkongzhanchang1 = toNum(row.momstraightlength3); // 标准孔展开长1
  const biaozhunkongzhanchang2 = toNum(row.momstraightlength4); // 标准孔展开长2

  // 右孔距 = 投影长 - 左孔距 - 中孔距
  if (touyingchang) {
    row.momylength = touyingchang - zuokongju - zhongkongju;
  }

  // A端长 = 左孔距 - 弯管投影长一/2
  if (zuokongju) {
    row.momupperend = zuokongju - touyingchangyi / 2;
  }

  // B端长 = 右孔距 - 弯管投影长二/2
  if (row.momylength) {
    row.momlowerend = row.momylength - touyingchanger / 2;
  }

  // C端长 = 中孔距 - 弯管投影长一/2 - 弯管投影长二/2
  if (zhongkongju) {
    row.momcend = zhongkongju - touyingchangyi / 2 - touyingchanger / 2;
  }

  // 展开长度 = 投影长 + 标准孔展开长1 - 标准孔投影长一 + 标准孔展开长2 - 标准孔投影长二
  row.momunfoldedlength = touyingchang + biaozhunkongzhanchang1 - bztouyingchang + biaozhunkongzhanchang2 - bzl2touyingchang;

  // JS中减法精度问题，所以全部需要toFixed(2)
  row.momunfoldedlength = Number(toNum(row.momunfoldedlength).toFixed(2));
  row.momupperend = Number(toNum(row.momupperend).toFixed(2));
  row.momlowerend = Number(toNum(row.momlowerend).toFixed(2));
  row.momcend = Number(toNum(row.momcend).toFixed(2));
  row.momylength = Number(toNum(row.momylength).toFixed(2));

  calculateBlankingLength(row);
}
// 计算落料长度 落料长度=展开长度+余量左+余量右+余量上+余量下
const calculateBlankingLength = (row: any) => {
  row.momblankinglength = toNum(row.momunfoldedlength) + toNum(row.momleftstraightlength) + toNum(row.momrightstraightlength) + toNum(row.momupperstraightlength) + toNum(row.momlowerstraightlength);
  row.momblankinglength = Number(toNum(row.momblankinglength).toFixed(2));
}
// 行选择
const handleSelect = (row: any) => {
  selections.value = row;
}
// 数据校验 true 通过
function validateData(data: any, index: number) {
  let str = "";
  let info = "";
  info = `第${index + 1}行：`;
  if (typeof data === 'object') {
    if (data.momcomponentdrawingno === "") {
      str += info + "未填写零件图号；";
    }
    if (data.momrequiredlength <= 0 && activeTab.value !== 1) {
      str += info + "未填写长度；";
    }
    if (data.momrequirednumber <= 0) {
      str += info + "未填写管子数量；";
    }
    if (activeTab.value === 0) {

    } else if (activeTab.value === 1) {
      if (data.momrequirednumber <= 0) {
        str += info + "未填写管子总数；";
      }
      if (data.momelbowheadnumber <= 0) {
        str += info + "未填写弯头数；";
      }
      if (data.material === null) {
        str += info + "未选择材质规格；";
      }
      if (!data.momtubepaneldrawingno) {
        str += info + "未填写管屏图号；";
      }
    }
    if (str) {
      ElNotification.warning(str);
      return false;
    }
    return true;
  }
  return false;
}

// 类名
const cellClass = ({ row }: any) => {
  if (row.source == "0") {
    return "blue-bg"
  }
  return ""
}
/* ✨ 5.方法声明 */

defineExpose({
  init,
  initWg,
})
</script>

<style lang="scss" scoped>
.nav {
  display: flex;

  .nav-list {
    // 禁止换行
    white-space: nowrap;
    overflow: hidden;
    text-overflow: ellipsis;
    list-style: none;

    &>li {
      padding-right: 14px;
    }
  }

}

.tab-box {
  padding-top: 10px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.btn-box {
  padding-top: 10px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  .btn-row {
    margin-left: 14px;
    display: flex;
    justify-content: flex-end;
  }

}

.batch-box {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-right: 10px;
}

.w100 {
  width: 180px;
}
</style>