<template>
  <div>
    <el-form :model="formData" label-suffix=" ：" ref="FORM" class="form-style">

      <div v-show="showOtherData">
        <el-radio-group v-model="dataType" size="small" @change="changeDataType">
          <!-- @vue-ignore -->
          <el-radio-button v-for="(item, index) in otherData" :label="index">{{ index === 0 ? '孔组件' :
            `数据项${index}` }}</el-radio-button>
          <el-radio-button :label="999" :disabled="editParmasAble">+&nbsp;添加数据</el-radio-button>
        </el-radio-group>
        <div class="fx-e-c">
          <el-divider content-position="right"></el-divider>
          <el-button type="danger" link size="small" @click="removeOtherData" v-show="rectShow"
            :disabled="editParmasAble">移除此项</el-button>
        </div>
      </div>

      <!-- <el-row :gutter="10">
        <el-col :span="12">
          <el-form-item label="X坐标" prop="momcolumnnumber">
            <el-input v-model.number="formData.momcolumnnumber" placeholder="X坐标" size="small"
              :disabled="editParmasAble" type="number"></el-input>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="Y坐标" prop="momlinenumber">
            <el-input v-model.number="formData.momlinenumber" placeholder="Y坐标" size="small" :disabled="editParmasAble"
              type="number"></el-input>
          </el-form-item>
        </el-col>
      </el-row> -->
      <div v-show="rectShow">
        <el-form-item label="是否装配管" prop="isAssemblyPipe">
          <el-switch v-model="formData.isAssemblyPipe" active-color="#13ce66" active-text="是" inactive-text="否"
            :disabled="editParmasAble" :active-value="1" :inactive-value="0"></el-switch>
        </el-form-item>
        <el-form-item label="是否接长" prop="isExtended">
          <el-switch v-model="formData.isExtended" active-color="#13ce66" active-text="是" inactive-text="否"
            :disabled="editParmasAble" :active-value="1" :inactive-value="0"></el-switch>
        </el-form-item>
        <el-form-item label="材质规格" prop="material">
          <el-select v-model="formData.material" placeholder="材质规格" size="small" filterable :disabled="editParmasAble"
            value-key="label">
            <el-option v-for="item in MaterialOpt" :key="item.id" :label="item.label" :value="item">
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="管子数量" prop="momrequirednumber">
          <el-input v-model.number="formData.momrequirednumber" placeholder="管子数量" size="small"
            :disabled="editParmasAble" type="number"></el-input>
        </el-form-item>
        <el-form-item label="设计长度" prop="momdesignlength">
          <el-input v-model="formData.momdesignlength" placeholder="长度" size="small" :disabled="editParmasAble"
            type="number" @change="calcRealLength"></el-input>
        </el-form-item>
        <div class="fi-group">
          <el-form-item label="余量" prop="marginType" label-width="60px" class="fx-c-c">
            <el-radio-group v-model="formData.marginType" class="fx" @change="clearPosition" :disabled="editParmasAble">
              <el-radio :label="1">左右余量</el-radio>
              <el-radio :label="0">上下余量</el-radio>
            </el-radio-group>
          </el-form-item>
          <el-form-item label="" style="padding-left: 60px;">
            <div class="fx" v-show="formData.marginType === 0">
              <label for="momuppermargin">上：<el-input size="small" :disabled="editParmasAble" class="min-input"
                  type="number" v-model="formData.momuppermargin" @change="calcRealLength"></el-input></label>
              <label for="momlowermargin">&nbsp;下：<el-input size="small" :disabled="editParmasAble" class="min-input"
                  type="number" v-model="formData.momlowermargin" @change="calcRealLength"></el-input></label>
            </div>
            <div class="fx" v-show="formData.marginType === 1">
              <label for="momleftmargin">左：<el-input size="small" :disabled="editParmasAble" class="min-input"
                  type="number" v-model="formData.momleftmargin" @change="calcRealLength"></el-input></label>
              <label for="momrightmargin">&nbsp;右：<el-input size="small" :disabled="editParmasAble" class="min-input"
                  type="number" v-model="formData.momrightmargin" @change="calcRealLength"></el-input></label>
            </div>
          </el-form-item>
        </div>
        <el-form-item label="实际长度" prop="momrequiredlength">
          <el-input v-model.number="formData.momrequiredlength" placeholder="实际长度" size="small"
            :disabled="editParmasAble" readonly></el-input>
        </el-form-item>

        <el-row :gutter="10">
          <el-col :span="15">
            <el-form-item label="成排弯" prop="mombendingend">
              <el-select v-model="formData.mombendingend" placeholder="选择管型" size="small" clearable
                :disabled="editParmasAble">
                <el-option label="上" value="上"></el-option>
                <el-option label="下" value="下"></el-option>
                <el-option label="左" value="左"></el-option>
                <el-option label="右" value="右"></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="9">
            <el-form-item label="R" prop="momisbending">
              <el-input v-model="formData.momisbending" placeholder="弯曲半径" size="small" type="number" class="min-input"
                :disabled="editParmasAble"
                @change="(val: string) => { formData.momisbending = toNumber(val) }"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="基准端" prop="momdatumterminal">
          <el-select v-model="formData.momdatumterminal" placeholder="选择基准" size="small" :disabled="editParmasAble">
            <el-option :label="headData.direction ? '左' : '上'" value="左"></el-option>
            <el-option :label="headData.direction ? '右' : '下'" value="右"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="斜 率" prop="momslope">
          <div class="fx-b-c" style="width: 100%;" v-if="!headData.direction">
            <el-input v-model="formData.momslope" placeholder="斜率" size="small" type="number" :disabled="editParmasAble"
              @change="(val: string) => { formData.momslope = toNumber(val) }"></el-input>
            <span>上:</span>
            <div class="top-angle-t" :class="{ 'active': formData.momlefttiltdirection == 1 }" title="向上倾斜"
              @click="changeSlopeType('l', 1)"></div>
            <div class="top-angle-b" :class="{ 'active': formData.momlefttiltdirection == 2 }" title="向下倾斜"
              @click="changeSlopeType('l', 2)"></div>
            <span>下:</span>
            <div class="btm-angle-t" :class="{ 'active': formData.momrighttiltdirection == 1 }" title="向上倾斜"
              @click="changeSlopeType('r', 1)"></div>
            <div class="btm-angle-b" :class="{ 'active': formData.momrighttiltdirection == 2 }" title="向下倾斜"
              @click="changeSlopeType('r', 2)"></div>
          </div>
          <div class="fx-b-c" style="width: 100%;" v-else>
            <el-input v-model="formData.momslope" placeholder="斜率" size="small" type="number"
              style="width: 100px;height: 24px;" :disabled="editParmasAble"
              @change="(val: string) => { formData.momslope = toNumber(val) }"></el-input>
            <span>左:</span>
            <div class="left-angle-l" :class="{ 'active': formData.momlefttiltdirection == 1 }" title="向左倾斜"
              @click="changeSlopeType('l', 1)"></div>
            <div class="left-angle-r" :class="{ 'active': formData.momlefttiltdirection == 2 }" title="向右倾斜"
              @click="changeSlopeType('l', 2)"></div>
            <span>右:</span>
            <div class="right-angle-l" :class="{ 'active': formData.momrighttiltdirection == 1 }" title="向左倾斜"
              @click="changeSlopeType('r', 1)"></div>
            <div class="right-angle-r" :class="{ 'active': formData.momrighttiltdirection == 2 }" title="向右倾斜"
              @click="changeSlopeType('r', 2)"></div>
          </div>
        </el-form-item>
        <el-form-item label="焊接位置 1/2" prop="momweldingposition1">
          <div class="fx">
            <el-input v-model="formData.momweldingposition1" placeholder="左侧焊接距离" size="small" type="number"
              @change="(val: string) => { formData.momweldingposition1 = toNumber(val) }"
              :disabled="editParmasAble"></el-input>
            <el-input v-model="formData.momweldingposition2" placeholder="右侧焊接距离" size="small" type="number"
              @change="(val: string) => { formData.momweldingposition2 = toNumber(val) }"
              :disabled="editParmasAble"></el-input>
            <el-tooltip content="位于次大屏两侧的焊接位置。" raw-content placement="top">
              <el-icon>
                <QuestionFilled />
              </el-icon>
            </el-tooltip>
          </div>
        </el-form-item>
        <el-form-item label="扁钢位置" prop="momflatsteelposition1">
          <div class="fx">
            <el-input v-model="formData.momflatsteelposition1" placeholder="上侧扁钢距离" size="small" type="number"
              @change="(val: string) => { formData.momflatsteelposition1 = toNumber(val) }"
              :disabled="editParmasAble"></el-input>
            <el-input v-model="formData.momflatsteelposition2" placeholder="下侧扁钢距离" size="small" type="number"
              @change="(val: string) => { formData.momflatsteelposition2 = toNumber(val) }"
              :disabled="editParmasAble"></el-input>
          </div>
        </el-form-item>
        <el-form-item label="扁钢宽度" prop="momflatsteelwidth">
          <el-input v-model="formData.momflatsteelwidth" placeholder="扁钢宽度" size="small" type="number"
            :disabled="editParmasAble || !formData.material" @change="setJJ"></el-input>
        </el-form-item>
        <div style="text-align: left;">
          <span>节 距：{{ formData.momsectiondistance }}</span>
        </div>
        <div class="fi-group" v-show="formType === 'gasrect'">
          <el-form-item label="气割形式" prop="momgascuttingform" v-show="false">
            <el-input v-model="formData.momgascuttingform" placeholder="气割形式" size="small" @change="setGasType"
              :disabled="editParmasAble"></el-input>
          </el-form-item>
          <el-form-item label="气割形式上边长" prop="gasTopLen">
            <el-input v-model="formData.gasTopLen" placeholder="气割形式" size="small" @change="setGasType"
              :disabled="editParmasAble"></el-input>
          </el-form-item>
          <el-form-item label="气割形式下边长" prop="gasBottomLen">
            <el-input v-model="formData.gasBottomLen" placeholder="气割形式" size="small" @change="setGasType"
              :disabled="editParmasAble || !formData.gasTopLen"></el-input>
          </el-form-item>
          <el-form-item label="左右焊接长度" prop="momweldingLeftLen">
            <div class="fx">
              <el-input v-model.number="formData.momweldingLeftLen" placeholder="左侧" size="small" type="number"
                @change="calcLeftWelding" :disabled="editParmasAble || !formData.gasTopLen"></el-input>
              <el-input v-model.number="formData.momweldingRightLen" placeholder="右侧" size="small" type="number"
                @change="calcRightWelding" :disabled="editParmasAble || !formData.gasTopLen"></el-input>
              <el-tooltip content="位于气割线两侧的焊接长度。" raw-content placement="top">
                <el-icon>
                  <QuestionFilled />
                </el-icon>
              </el-tooltip>
            </div>
          </el-form-item>
          <el-form-item label="共用段" prop="iscommonsection">
            <el-radio-group v-model="formData.iscommonsection" :disabled="editParmasAble" size="small">
              <el-radio :label="0">否</el-radio>
              <el-radio :label="1">左</el-radio>
              <el-radio :label="2">右</el-radio>
            </el-radio-group>
          </el-form-item>
          <el-form-item label="合并下料" prop="momby6">
            <el-radio-group v-model="formData.momby6" :disabled="editParmasAble" size="small">
              <el-radio :label="0">否</el-radio>
              <el-radio :label="1">是</el-radio>
            </el-radio-group>
          </el-form-item>
        </div>
      </div>

      <div v-show="formType === 'kong'">
        <!-- 切换常规孔组件 和 图片孔组件 文字显示在内部-->
        <div class="fx-s-c" style="margin: 5px 0;">
          <span>孔组件类型：</span>
          <el-radio-group v-model="formData.kongType" :disabled="editParmasAble" size="small">
            <el-radio :label="0">常规孔组件</el-radio>
            <el-radio :label="1">图片孔组件</el-radio>
          </el-radio-group>
        </div>


        <el-form-item label="组件编号" prop="momholeassemblyno">
          <el-input v-model="formData.momholeassemblyno" placeholder="编号" size="small"
            :disabled="editParmasAble"></el-input>
        </el-form-item>
        <div v-show="formData.kongType === 0">
          <el-form-item label="实际长度" prop="momrequiredlength">
            <el-input v-model="formData.momrequiredlength" placeholder="长度" size="small" :disabled="editParmasAble"
              type="number" @change="autoKongDistance"></el-input>
          </el-form-item>
          <el-form-item label="管子数量" prop="momrequirednumber">
            <el-input v-model.number="formData.momrequirednumber" placeholder="管子数量" size="small"
              :disabled="editParmasAble" type="number"></el-input>
          </el-form-item>
          <el-form-item label="左侧孔距" prop="kongLeftDistance">
            <el-input v-model.number="formData.kongLeftDistance" placeholder="孔左侧距离" size="small"
              :disabled="editParmasAble" type="number" @change="calckongRightDistance"></el-input>
          </el-form-item>
          <el-form-item label="右侧孔距" prop="kongRightDistance">
            <el-input v-model.number="formData.kongRightDistance" placeholder="孔右侧距离" size="small"
              :disabled="editParmasAble" type="number" @change="calckongLeftDistance"></el-input>
          </el-form-item>

          <el-form-item label="斜 率" prop="momslope">
            <div class="fx" v-if="!headData.direction">
              <span>上:</span>
              <div class="top-angle-t" :class="{ 'active': formData.momlefttiltdirection == 1 }" title="向上倾斜"
                @click="changeSlopeType('l', 1)"></div>
              <div class="top-angle-b" :class="{ 'active': formData.momlefttiltdirection == 2 }" title="向下倾斜"
                @click="changeSlopeType('l', 2)"></div>
              <span>下:</span>
              <div class="btm-angle-t" :class="{ 'active': formData.momrighttiltdirection == 1 }" title="向上倾斜"
                @click="changeSlopeType('r', 1)"></div>
              <div class="btm-angle-b" :class="{ 'active': formData.momrighttiltdirection == 2 }" title="向下倾斜"
                @click="changeSlopeType('r', 2)"></div>
            </div>
            <div class="fx" v-else>
              <span>左:</span>
              <div class="left-angle-l" :class="{ 'active': formData.momlefttiltdirection == 1 }" title="向左倾斜"
                @click="changeSlopeType('l', 1)"></div>
              <div class="left-angle-r" :class="{ 'active': formData.momlefttiltdirection == 2 }" title="向右倾斜"
                @click="changeSlopeType('l', 2)"></div>
              <span>右:</span>
              <div class="right-angle-l" :class="{ 'active': formData.momrighttiltdirection == 1 }" title="向左倾斜"
                @click="changeSlopeType('r', 1)"></div>
              <div class="right-angle-r" :class="{ 'active': formData.momrighttiltdirection == 2 }" title="向右倾斜"
                @click="changeSlopeType('r', 2)"></div>
            </div>
          </el-form-item>
        </div>

        <div v-show="formData.kongType === 1">
          <el-form-item label="宽度(长度)" prop="momrequiredlength">
            <el-input v-model="formData.momrequiredlength" placeholder="宽度" size="small" :disabled="editParmasAble"
              type="number" clearable></el-input>
          </el-form-item>
          <el-form-item label="高度(根数)" prop="momrequirednumber">
            <el-input v-model.number="formData.momrequirednumber" placeholder="高度" size="small" :disabled="editParmasAble"
              type="number" clearable></el-input>
          </el-form-item>
          <div class="upload-box fx-s-c">
            <i style="white-space: nowrap;">图片：&nbsp;</i>
            <div class="upload-mask" v-show="editParmasAble"></div>
            <el-upload action="/" :limit="1" list-type="picture-card" :on-exceed="handleExceed" :auto-upload="true"
              accept=".png,.jpg,.jpeg" ref="UPLOAD" :http-request="uploadFile" v-model="fileList"
              class="min-picture-card">
              <div class="fx-col fx-c-c file-box">
                <el-icon style="color: #07c160;">
                  <Upload />
                </el-icon>
                <div style="padding: 0.2rem 0;" class="red" v-if="formData.momkzjsketchid">重新上传图片</div>
                <div style="padding: 0.2rem 0;" v-else>点击选择图片</div>
              </div>
              <template #file="{ file }">
                <div>
                  <img class="el-upload-list__item-thumbnail" :src="file.url" alt="图片" width="100" height="100" />
                  <span class="el-upload-list__item-actions">
                    <span class="el-upload-list__item-preview" @click="deletePicture(file)">
                      <el-icon>
                        <Delete />
                      </el-icon>
                    </span>
                  </span>
                </div>
              </template>
            </el-upload>
          </div>
        </div>

        <el-form-item label="对接焊口数" prop="buttweldjointcount">
          <el-input-number v-model.number="formData.buttweldjointcount" placeholder="数量" size="small" 
            :disabled="editParmasAble"></el-input-number>
        </el-form-item>

        <div class="fi-group">
          <el-form-item label="焊缝" prop="weldingNumber">
            <el-input-number v-model.number="formData.weldingNumber" placeholder="焊缝" size="small" @change="setWeld"
              :disabled="editParmasAble"></el-input-number>
          </el-form-item>
          <div class="fx-warp">
            <div class="fx" v-for="(item, index) in formData.weldingRecordList" :key="index" style="margin-bottom: 5px;">
              <el-input v-model.number="item.momweldcount" placeholder="数量" size="small" :disabled="editParmasAble"
                style="width: 90px" @change="calcWeldLength(item)">
                <template #prefix>数量：</template>
              </el-input>
              <el-input v-model.number="item.momweldlength" placeholder="长度" size="small" :disabled="editParmasAble"
                style="width: 90px" @change="calcWeldLength(item)">
                <template #prefix>长度：</template>
              </el-input>
              <el-input v-model.number="item.total" placeholder="总长" size="small" :disabled="true"
                style="width: 95px">
                <template #prefix>合计：</template>
              </el-input>
            </div>
            <div class="total-welding-length" v-show="weldingShow">
              <span>焊缝总长：{{ formData.totalWeldingLength }}</span>
            </div>
          </div>
        </div>
      </div>

      <div class="fi-group">
        <el-form-item label="挖孔" prop="momholenumber">
          <el-input-number v-model.number="formData.momholenumber" placeholder="挖孔数" size="small" @change="setKongArr"
            :disabled="editParmasAble"></el-input-number>
        </el-form-item>
        <div class="fx-warp">
          <div class="fx" v-for="(item, index) in formData.holeInfoList" :key="index" style="margin-bottom: 5px;">
            <el-select v-model="item.location" placeholder="" size="small" style="width: 70px" :disabled="editParmasAble">
              <el-option :label="headData.direction ? '左' : '上'" value="0"></el-option>
              <el-option label="中" value="1"></el-option>
              <el-option :label="headData.direction ? '右' : '下'" value="2"></el-option>
            </el-select>
            <el-input v-model.number="item.number" placeholder="根数" size="small" :disabled="editParmasAble"
              style="width: 90px">
              <template #prefix>根数：</template>
            </el-input>
            <el-input v-model.number="item.holenumber" placeholder="编号" size="small" :disabled="editParmasAble"
              style="width: 90px">
              <template #prefix>编号：</template>
            </el-input>
          </div>
        </div>
      </div>

    </el-form>
  </div>
</template>
<script lang="ts" setup>
import { computed, inject, reactive, ref } from 'vue';
import { DrawItem } from '../../types/liaodan';
import { $delete, $post } from '@/utils/request';
import { deepClone } from '@/utils/tool';
import { ElNotification } from 'element-plus';
import { createItem } from '../utils'

/* ✨ 1.变量声明 */
const props = defineProps({
  editParmasAble: { type: Boolean, default: false }, // 是否可编辑
})

const rectShow = computed(() => {
  return formData.type === 'gasrect' || formData.type === 'rect'
}) // 显示矩形参数
const weldingShow = computed(() => { 
  return formData.type === 'kong' && formData.weldingRecordList && formData.weldingRecordList.length > 0
})

const MaterialOpt = inject<any[]>('MaterialOpt', []);
const headData = inject<any>('headData');
const formType = computed(() => { return formData.type }) // 表单类型

const fileList = ref<any[]>([]) // 文件列表

const dataType = ref<number>(0) // 数据类型
const otherData = ref<any>([]) // 其他数据
const showOtherData = computed(() => {
  return otherData.value.length !== 0 && otherData.value[0].type === 'kong'
}) // 是否显示其他数据

// 表单数据
const formData = reactive<DrawItem>({
  id: "", //id
  parent: "", //父id
  type: "rect", //类型
  gasImg: "", //气割图片
  material: "", //材质规格
  compNo: "", //图号
  momdesignlength: 0,// 长度
  momrequiredlength: 0,// 实际长度
  marginType: 0,// 余量位置
  momleftmargin: 0,// 余量
  momrightmargin: 0,
  momuppermargin: 0,
  momlowermargin: 0,
  momrequirednumber: 1,// 管子数
  mombendingend: '',// 管型
  momisbending: 0,// 弯曲半径
  momdatumterminal: '左',// 基准
  momoffsetdirection: "",// 标记方向
  momspacingside: "",// 间距值标记
  momindentationdistance: 0,// 缩进量
  momlefttiltdirection: 0,// 左端斜率类型 1 左  2 右 
  momrighttiltdirection: 0,// 右端斜率类型 1 左  2 右 
  momslope: 0,// 斜率
  momsectiondistance: 0,// 节距
  momflatsteelwidth: 0,// 宽度
  // 焊接距离
  momweldingposition1: 0,
  momweldingposition2: 0,
  // 扁钢距离
  momflatsteelposition1: 0,
  momflatsteelposition2: 0,
  gasColor: "", // 气割颜色
  momgascuttingflatsteel1: 0, // 气割平直钢位置1
  momgascuttingflatsteel2: 0,
  distanceGasTopWidth: 0, // 气割平直钢位置1的相对距离
  distanceGasBottomWidth: 0,
  gasBottomLen: 0, // 气割形式下边长
  gasTopLen: 0, // 气割形式上边长
  momgascuttingform: "", // 气割形式
  kongType: 0, // 孔类型
  momholeassemblyno: "",// 组件编号
  momesignature: "",// 附件
  momkzjsketchid: "",// 附件id
  momholenumber: 0, // 孔数
  isAssemblyPipe: 0,// 是否组装管道
  isExtended: 0,// 是否接长
  holeInfoList: [], // 挖孔信息
  weldingNumber: 0,// 焊缝数量
  weldingRecordList: [], // 焊接记录
  totalWeldingLength: 0,// 焊缝总长
  momweldingposition3: 0, // 焊接位置3
  momweldingposition4: 0, // 焊接位置4
  momlinenumber: 0,
  momcolumnnumber: 0,
  points: [], // 坐标点
  action: [], // 操作列表
});

// 文件上传
const UPLOAD = ref<any>()
const FORM = ref<any>()

const handleExceed = (file: any) => {
  UPLOAD.value.clearFiles();
  UPLOAD.value.handleStart(file[0]);
}

// 数据校验 true 通过
function validateData(data: DrawItem, tip = "" /*其他提示信息*/) {
  let str = "";
  if (!data.momrequirednumber || data.momrequirednumber <= 0) {
    str += "管子数量必须大于0；";
  }
  if (data.type === 'kong') {
    if (!data.momholeassemblyno) {
      str += "未填写孔组件编码;";
    }
    if (data.kongType === 1) {
      if (!data.momrequiredlength || !data.momrequirednumber) {
        str += "未填写图片孔组件宽高;";
      }
      if (!data.momkzjsketchid) {
        str += "未上传图片;";
      }
    } else {
      if (!data.momrequirednumber || data.momrequirednumber <= 0) {
        str += "管子数量必须大于0；";
      }
      if (!data.momdesignlength || data.momdesignlength <= 0) {
        str += "设计长度必须大于0；";
      }
      if (data.momrequiredlength < data.kongLeftDistance || data.momrequiredlength < data.kongRightDistance) {
        str += '孔距不能超出设计长度！';
      }
    }
  } else {
    if (!data.momrequirednumber || data.momrequirednumber <= 0) {
      str += "管子数量必须大于0；";
    }
    if (!data.momdesignlength || data.momdesignlength <= 0) {
      str += "设计长度必须大于0；";
    }
    if (!data.material) {
      str += "未选择材质规格;";
    }

    if (data.type === 'rect') {
      if (data.isAssemblyPipe !== 1 && (data.momflatsteelwidth <= 0 || !data.momflatsteelwidth)) {
        str += "未填写扁钢宽度；";
      }

    } else if (data.type === 'gasrect') {
      if (!data.gasTopLen || !data.gasBottomLen) {
        str += "未填写气割形式；";
      }
      if (data.gasTopLen && data.gasBottomLen && (data.gasTopLen >= data.momrequiredlength || data.gasBottomLen >= data.momrequiredlength)) {
        str += "气割形式不能超过管子长度；"
        console.log(data.gasTopLen, data.gasBottomLen, data.momrequiredlength);

      }
    }
  }
  if (str) {
    str = tip + str;
    ElNotification.warning(str);
    return false;
  }
  return true;
}

/* ✨ 2.函数 */

// 切换数据项
const changeDataType = (type: number) => {
  const oldIndex = otherData.value.findIndex((item: DrawItem) => formData.id === item.id);
  if (type === 999) {
    otherData.value[oldIndex] = deepClone(formData);

    Object.assign(formData, createItem());
    formData.source = 1;
    otherData.value.push(deepClone(formData));
    dataType.value = otherData.value.length - 1;
  } else {
    otherData.value[oldIndex] = deepClone(formData);
    Object.assign(formData, otherData.value[type]);
  }

}
// 移除数据项
const removeOtherData = () => {
  const id = formData.id;
  let index = 0;
  otherData.value = otherData.value.filter((item: DrawItem, i: number) => {
    index = i - 1;
    return item.id !== id;
  });
  changeDataType(index);
}

// 转数字并去除-号
const toNumber = (str: string | number = 0) => {
  str = String(Number(str))
  return Number(str.replace(/-/g, ''));
}
// 计算余量+长度
const calcRealLength = () => {
  if (formData.type !== 'kong') {
    formData.momleftmargin = toNumber(formData.momleftmargin);
    formData.momrightmargin = toNumber(formData.momrightmargin);
    formData.momuppermargin = toNumber(formData.momuppermargin);
    formData.momlowermargin = toNumber(formData.momlowermargin);
    formData.momdesignlength = toNumber(formData.momdesignlength);
    if (formData.marginType === 0) {
      formData.momrequiredlength = formData.momdesignlength + (formData.momuppermargin + formData.momlowermargin) * (formData.gasTopLen ? 2 : 1);
    } else {
      formData.momrequiredlength = formData.momdesignlength + (formData.momleftmargin + formData.momrightmargin) * (formData.gasTopLen ? 2 : 1);
    }
  } else {
    const len = toNumber(formData.momdesignlength || formData.momrequiredlength);
    formData.momrequiredlength = len;
    formData.momdesignlength = len;
  }
}

// 计算孔距
const calckongLeftDistance = (val: number) => {
  formData.kongLeftDistance = formData.momrequiredlength - val;
}
const calckongRightDistance = (val: number) => {
  formData.kongRightDistance = formData.momrequiredlength - val;
}
const autoKongDistance = (val: number) => {
  formData.kongLeftDistance = toNumber(val) / 2;
  formData.kongRightDistance = toNumber(val) / 2;
  formData.momdesignlength = formData.momrequiredlength;
}

// 根据焊接长度计算焊接位置3、4
const calcLeftWelding = (val: number) => {
  if (formData.gasTopLen) {
    formData.momweldingposition3 = formData.gasTopLen - formData.momweldingposition1 - val;
    formData.momgascuttingflatsteel1 = formData.momweldingposition3;
  }
}
const calcRightWelding = (val: number) => {
  if (formData.gasTopLen) {
    formData.momweldingposition4 = formData.momrequiredlength - formData.gasTopLen - formData.momweldingposition2 - val;
    formData.momgascuttingflatsteel2 = formData.momweldingposition4;
  }
}

// 设置斜率类型
const changeSlopeType = (position: string, type: number) => {
  if (!props.editParmasAble) {
    if (position === 'l') {
      if (formData.momlefttiltdirection == type) {
        formData.momlefttiltdirection = 0;
      } else {
        formData.momlefttiltdirection = type;
      }
    } else if (position === 'r') {
      if (formData.momrighttiltdirection == type) {
        formData.momrighttiltdirection = 0;
      } else {
        formData.momrighttiltdirection = type;
      }
    }
  }
}

// 清空余量
const clearPosition = () => {
  formData.momleftmargin = 0;
  formData.momrightmargin = 0;
  formData.momuppermargin = 0;
  formData.momlowermargin = 0;
  formData.momrequiredlength = formData.momdesignlength;
}

// 上传文件请求
const uploadFile = (options: any) => {
  let formdata = new FormData();
  formdata.append("files", options.file);
  $post("/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload", formdata, {}, {
    headers: { "Content-Type": "multipart/form-data" }
  }).then((res: any) => {
    formData.momkzjsketchid = res;
  })
}

// 删除图片
const deletePicture = (file: any) => {
  $delete(`/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/${formData.momkzjsketchid}`, {}).then(() => {
    UPLOAD.value.clearFiles();
    formData.momkzjsketchid = "";
  })
}

// 根据挖孔数添加孔洞信息
const setKongArr = () => {
  formData.holeInfoList = formData.holeInfoList || [];
  if (formData.holeInfoList.length > formData.momholenumber) {
    formData.holeInfoList.splice(formData.momholenumber, formData.holeInfoList.length - formData.momholenumber)
  } else {
    const len = formData.momholenumber - formData.holeInfoList.length;
    for (let i = 0; i < len; i++) {
      formData.holeInfoList.push({ location: '0', number: 0, holenumber: 'wk-' + (formData.holeInfoList.length) })
    }
  }
}
// 根据焊缝数添加焊缝信息
const setWeld = () => {
  formData.weldingRecordList = formData.weldingRecordList || [];
  if (formData.weldingRecordList.length > formData.weldingNumber) {
    formData.weldingRecordList.splice(formData.weldingNumber, formData.weldingRecordList.length - formData.weldingNumber)
  } else {
    const len = formData.weldingNumber - formData.weldingRecordList.length;
    for (let i = 0; i < len; i++) {
      formData.weldingRecordList.push({ momweldlength: 0, momweldcount: 0, momholecount: 0 , total: 0 })
    }
  }
  formData.weldingRecordList.forEach((item:any)=>{ calcWeldLength(item) });
}
// 计算焊缝总长度
const calcWeldLength = (data: { total: number; momweldlength: number; momweldcount: number; }) => { 
  // 每一项的总长
  data.total = data.momweldlength * data.momweldcount;
  // 全部焊缝总长
  formData.totalWeldingLength = formData.weldingRecordList?.reduce((acc, cur) => acc + cur.total, 0);
}

// 获取孔组编号
const getHoleAssemblyNo = () => {
  return $post('/api/dgmompt/dgmomgl/v1.0/Material/queryHoleassemblyno', { partplanid: headData.id }, {}, { headers: { Repeat: false } }, false)
    .then((res: any) => {
      let nos = res.data;

      return nos;
    });
}

// 重置孔组件数据
const resetKongData = (type: number) => {
  if (type === 1) {
    // 初始化常规孔组件
  } else if (type === 0) {
    // 初始化图片孔组件
    formData.momkzjsketchid = "";
    UPLOAD.value.clearFiles();
  }
}
//设置默认值
const setDefaultData = (data: DrawItem) => {
  otherData.value = [];
  dataType.value = 0;
  if (data) {
    UPLOAD.value.clearFiles();
    Object.assign(formData, deepClone(data));
    if (data.type === 'kong') {
      formData.kongType = data.momkzjsketchid ? 1 : 0;
      // 自动获取孔组编号
      if (data.momholeassemblyno === "") {
        getHoleAssemblyNo().then((res: any) => {
          formData.momholeassemblyno = res;
        });
      }
      if (otherData.value.length === 0) {
        otherData.value.push(deepClone(formData));
        if (data.otherData && data.otherData.length > 0) { // 回显其他数据
          otherData.value.push(...data.otherData);
        }
      }
      if (formData.weldingRecordList && formData.weldingRecordList.length > 0) {
        formData.weldingRecordList.forEach((item:any)=>{ calcWeldLength(item) });
      }
      
    }
  }
}
// 设置节距
function setJJ(val: number) {
  formData.momflatsteelwidth = toNumber(val);
  formData.momsectiondistance = formData.momflatsteelwidth + toNumber(formData.material.momdiameter);
  // 重置拼屏形式
  formData.momsplicingscreenform = "";
}
// 设置气割形式
function setGasType() {
  formData.gasTopLen = toNumber(formData.gasTopLen);
  formData.gasBottomLen = toNumber(formData.gasBottomLen);
  formData.gasTop = formData.gasTopLen;
  formData.gasBottom = formData.gasBottomLen;
  if (!formData.gasTopLen || !formData.gasBottomLen) {
    formData.momgascuttingform = "";
  } else {
    formData.momgascuttingform = `${formData.gasTopLen}+${formData.gasBottomLen}`
  }
}
// get方法
const getFormData = () => {
  let flag = validateData(formData);
  if (!flag) {
    return false;
  }
  calcRealLength();
  // 输出表单信息前判断孔组件类型，如果是图片孔则清空常规孔数据
  if (formData.type === 'kong') {
    resetKongData(formData.kongType);
  }
  if (otherData.value.length > 1) {
    // 切回孔组件并记录其他数据
    changeDataType(0);
  }
  formData.otherData = [];
  otherData.value.forEach((item: DrawItem) => {
    if (item.id !== formData.id) {
      formData.otherData.push(item);
    }
  });
  // 检验其他数据是否合法
  formData.otherData.forEach((item: DrawItem, index: number) => {
    if (!validateData(item, `数据项${index}：`)) {
      flag = false;
    }
  });
  if (!flag) {
    return false;
  }
  return formData;
}

const resetFormData = () => {
  FORM.value && FORM.value.resetFields()
  UPLOAD.value.clearFiles();
}

defineExpose({
  setDefaultData,
  getFormData,
  resetFormData
});

</script>


<style lang="scss" scoped>
.right-angle-l,
.left-angle-l,
.left-angle-r,
.right-angle-r,
.top-angle-t,
.top-angle-b,
.btm-angle-t,
.btm-angle-b {
  margin: 0 4px;
  width: 0;
  height: 0;
  border: 28px solid transparent;
}

.right-angle-l {
  border-left: 16px solid #b6b6b6;
  border-bottom: none;
  border-right: none;

  &.active {
    border-left: 16px solid red;
  }
}

.right-angle-r {
  margin-top: 3px;
  border-left: 16px solid #b6b6b6;
  border-top: none;
  border-right: none;

  &.active {
    border-left: 16px solid red;
  }
}

.left-angle-l {
  margin-top: 3px;
  border-right: 16px solid #b6b6b6;
  border-top: none;
  border-left: none;

  &.active {
    border-right: 16px solid red;
  }
}

.left-angle-r {
  border-right: 16px solid #b6b6b6;
  border-bottom: none;
  border-left: none;

  &.active {
    border-right: 16px solid red;
  }
}

.top-angle-t {
  border: 18px solid transparent;
  margin-top: 3px;
  border-bottom: 20px solid #b6b6b6;
  border-top: none;
  border-left: none;

  &.active {
    border-bottom: 20px solid red;
  }
}

.top-angle-b {
  border: 18px solid transparent;
  margin-top: 3px;
  border-bottom: 20px solid #b6b6b6;
  border-top: none;
  border-right: none;

  &.active {
    border-bottom: 20px solid red;
  }
}

.btm-angle-t {
  border: 18px solid transparent;
  margin-top: 5px;
  border-top: 20px solid #b6b6b6;
  border-bottom: none;
  border-left: none;

  &.active {
    border-top: 20px solid red;
  }
}

.btm-angle-b {
  border: 18px solid transparent;
  margin-top: 5px;
  border-top: 20px solid #b6b6b6;
  border-bottom: none;
  border-right: none;

  &.active {
    border-top: 20px solid red;
  }
}

.right-angle-l:hover,
.left-angle-l:hover,
.left-angle-r:hover,
.right-angle-r:hover {
  cursor: pointer;
}

.el-form-item {
  margin-bottom: 2px;
}

.min-input {
  width: 62px;
}

.el-checkbox {
  margin-right: 13px;
}

.btn-box {
  padding: 20px 0 10px 0;
}

.fi-group {
  border: 1px solid #dcdfe6;
  padding: 0 5px;
  border-radius: 5px;
  background-color: #dcdfe6;
  margin: 5px 0;
}

.fx-bitem {
  width: 50%;
  display: flex;
  padding-right: 3px;
  align-items: center;
}

.fx-bitem .el-form-item__label {
  padding: 0;
}

.upload-box {
  position: relative;

  .upload-mask {
    z-index: 2;
    position: absolute;
    width: 100%;
    height: 100%;
    background-color: #f5f7fa9f;
  }

  .file-box {
    border: 1px dashed #8f9196;
    border-radius: 5px;
    width: 100px;
  }
}

.other-data {
  padding: 10px 0 0 10px;
  display: inline-block;
}

.total-welding-length{
  width: 100%;
  text-align: left;
}
</style>