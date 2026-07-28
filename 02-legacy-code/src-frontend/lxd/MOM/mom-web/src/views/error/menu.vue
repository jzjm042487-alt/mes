<template>
  <div id="menuPage">
    <div class="web-body-bg fx-col">
      <div class="head-demo">
        <el-button link type="primary" class="ysbt" @click="collapse = !collapse">路由菜单</el-button>
      </div>
      <div class="contain fx-fill">
        <el-menu class="menu-demo" :router="true" :class="{ 'close-menu-vertical-demo': collapse }"
          text-color="#f0ffff">
          <el-form-item label="" class="menu-demo-search">
            <el-input v-model="search" placeholder="搜索" clearable autofocus></el-input>
          </el-form-item>
          <el-menu-item v-for="item in RouteList" :index="item.path">
            <span>{{ item.meta.title }}</span>
            <el-icon style="margin-left: auto;">
              <ArrowRight />
            </el-icon>
          </el-menu-item>
        </el-menu>
        <div class="test-demo fx-col">
          <div class="btn-group">
            <el-button type="primary" @click="printCode">表单请求</el-button>
            <el-button type="primary" @click="logonOut">退出登录</el-button>
            <el-button type="danger" @click="inputTest">测试</el-button>
            <el-button type="primary" @click="openConf">配置</el-button>
            <el-button type="primary" @click="initLiaoDanTest">料单测试</el-button>
            <div style="width: 240px;margin: 0 10px;">
              <el-input v-model="fileId" placeholder="文件id">
                <template #append>
                  <el-button type="primary" @click="Preview">预览</el-button>
                </template>
              </el-input>
            </div>
          </div>
          <Test></Test>
        </div>
      </div>
    </div>

    <el-dialog v-model="visible" title="测试配置" width="80%">
      <el-form :model="formData" label-width="auto" inline class="fx-s-s">
        <el-form-item label="TOKEN">
          <el-input v-model="formData.token" placeholder="cookies,转发到5200用" type="textarea" rows="1"></el-input>
        </el-form-item>
        <el-form-item label="关键字符">
          <template #label>
            关键字符<el-tooltip effect="dark" content="从api中识别是否包含此关键字符" placement="top">
              <el-icon><QuestionFilled /></el-icon>
            </el-tooltip>
          </template>
          <el-input v-model="formData.rule" placeholder="关键字符"></el-input>
        </el-form-item>
        <el-form-item label="转发地址">
          <el-input v-model="formData.ip" placeholder="协议://IP:端口(穿透也可)"></el-input>
        </el-form-item>
        <el-form-item label="全局匹配">
          <template #label>
            全局匹配<el-tooltip effect="dark" content="关闭时,从api起始字符识别,开启后,将识别整个api中是否包含关键字符" placement="top">
              <el-icon><QuestionFilled /></el-icon>
            </el-tooltip>
          </template>
          <el-switch v-model="formData.global" placeholder="正则g" :active-value="1" :inactive-value="0"></el-switch>
        </el-form-item>
        <div style="margin-left: auto;flex-wrap: nowrap;display: flex;">
          <el-button type="primary" @click="setToken">TOKEN</el-button>
          <el-tooltip effect="dark" content="规则按序号识别，识别到即终止" placement="bottom">
            <el-button type="primary" @click="setConf" :disabled="addRuleAble">添加</el-button>
          </el-tooltip>
        </div>
      </el-form>
      <div class="conf-table">
        <VTable :columns="CloumnConf" :table-data="tableData">
          <template #act_slot="{ index }">
            <el-button @click="removeConf(index)" type="danger">移除</el-button>
            <el-button @click="topConf(index)" type="primary">置顶</el-button>
          </template>
        </VTable>
      </div>
    </el-dialog>

    <el-dialog title="文件预览" v-model="previewVisible" :close-on-click-modal="false" top="4vh" center width="80%">
      <iframe :src="fileUrl" frameborder="0" style="width: 100%; height: 800px"></iframe>
    </el-dialog>

    <el-dialog title="料单测试" v-model="liaoDanTestVisible" fullscreen>
      <LiaoDanTest ref="LiaoDanTestRef" :data="liaoDanTestData" :w-ratio="7.5" :h-ratio="6"></LiaoDanTest>
    </el-dialog>
  </div>
</template>
<script lang="ts" setup>
import { routes } from "@/router/index";
import { $post } from "@/utils/request";
import { ElNotification } from "element-plus";
import { ref, computed, reactive, nextTick } from "vue";
import axios from "axios";
import cache from "@/utils/cache";
import Test from "./Test.vue"
import VTable from "@/components/table/index.vue";
import { saveAs } from 'file-saver'



import LiaoDanTest from "@/views/LiaoDan/component/edits/newDraw.vue";
const liaoDanTestVisible = ref(false);
const LiaoDanTestRef = ref<any>();
const liaoDanTestData = ref<any>({});

const initLiaoDanTest = function(){
  liaoDanTestData.value = [
  {
    "id": "b05b2197-b809-427c-b1b0-ced9f2267f58",
    "type": "rect",
    "kongType": 0,
    "momkzjsketchid": null,
    "tip": "",
    "active": false,
    "momlefttiltdirection": 1,
    "momrighttiltdirection": 0,
    "momdesignlength": 6500,
    "momrequiredlength": 6500,
    "marginType": 1,
    "momleftmargin": 0,
    "momrightmargin": 0,
    "momuppermargin": 0,
    "momlowermargin": 0,
    "momrequirednumber": 14,
    "mombendingend": null,
    "momisbending": 0,
    "momdatumterminal": "左",
    "momoffsetdirection": "左",
    "momspacingside": null,
    "momindentationdistance": 6.6,
    "momslope": 0,
    "momsectiondistance": 48.1,
    "momflatsteelwidth": 10,
    "momweldingposition1": 0,
    "momweldingposition2": 0,
    "momweldingposition3": 0,
    "momweldingposition4": 0,
    "momweldingLeftLen": 0,
    "momweldingRightLen": 0,
    "momcolumnnumber": 33,
    "momlinenumber": 109,
    "points": null,
    "action": [
      "copy",
      "delete",
      "top",
      "bottom"
    ],
    "copydata": [],
    "comments": "",
    "momflatsteelposition1": 0,
    "momflatsteelposition2": 0,
    "isGas": 0,
    "gasCode": 0,
    "gasColor": "",
    "momgascuttingflatsteel1": 0,
    "momgascuttingflatsteel2": 0,
    "momholenumber": 0,
    "holeInfoList": [],
    "weldingNumber": 0,
    "weldingRecordList": null,
    "momholeassemblyno": null,
    "kongLeftDistance": 0,
    "kongRightDistance": 0,
    "kongWidth": 0,
    "kongHeight": 0,
    "buttweldjointcount": 0,
    "isAssemblyPipe": 0,
    "material": null,
    "momgraphdata": "{\"attrs\":{\"type\":\"rowgroup\",\"shapeType\":\"rect\",\"id\":\"4f0c9f57-4a52-491c-9b4f-d5ba84f6581d\",\"y\":109,\"x\":33,\"action\":[\"copy\",\"delete\",\"top\",\"bottom\"],\"zindex\":0,\"yzg\":\"\",\"draggable\":true,\"kongWidth\":0,\"kongHeight\":0,\"name\":\"object\"},\"className\":\"Group\",\"children\":[{\"attrs\":{\"tip\":\"\",\"isShape\":true,\"id\":\"4f0c9f57-4a52-491c-9b4f-d5ba84f6581d\",\"type\":\"rect\",\"points\":[0,0,909.0909090909091,0,909.0909090909091,84,25.984244967208355,84],\"closed\":true,\"stroke\":\"black\",\"fill\":\"#FFFFFFEF\"},\"className\":\"Line\"},{\"attrs\":{\"text\":\"L=6000(14根)\",\"id\":\"4f0c9f57-4a52-491c-9b4f-d5ba84f6581d\",\"x\":411.54398970170456,\"y\":36,\"fill\":\"black\",\"fontSize\":14,\"align\":\"center\"},\"className\":\"Text\"}]}",
    "yzg": "",
    "zindex": 0,
    "source": 0,
    "iscommonsection": 0,
    "isborrow": null,
    "hide": false,
    "isMerge": 0,
    "parentid": null,
    "version": null,
    "mompartorderplanid": "a40159f8-daab-46e5-bef8-c38e8f8c6b0c",
    "momjobnumber": "2025051901",
    "mompartdrawingno": "60S1121MX",
    "mompartdrawingname": "下部前墙水冷壁",
    "momcomponentdrawingno": "23S112-2-0",
    "momsmallscreenform": "6,4,4",
    "momsplicingscreenform": "6+4+4",
    "momflatsteellength": null,
    "momweldlength": null,
    "momgascuttingform": null,
    "momsketchno": null,
    "momsketchid": null,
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
    "momcomponentid": "e1782b9c-5f90-4adf-8ca3-0efc07082d87",
    "mompartname": "管屏",
    "momsplicingscreengroup": null,
    "momsplicingscreenorder": null,
    "momheadflatsteel": null,
    "momtailflatsteel": null,
    "momscreennumber": "1",
    "mommaterial": "15CrMoG",
    "momspecification": "φ38.1×7",
    "momhandwelding": null,
    "momrightsectiondistance": null,
    "momremark": null,
    "momflatsteelbearing": null,
    "momassemblysketch": null,
    "mommergematerials": null,
    "mommergenumber": null,
    "momby3": null,
    "momweldingattachmentid": null,
    "momassemblyattachmentid": null,
    "momassemblysketchid": null,
    "diagramfileup": null,
    "zpdiagramfileup": null,
    "momwallthickness": "7",
    "momdiameter": "38.1",
    "momholeinfo": null,
    "momcompilationstatus": null,
    "momdirection": 0,
    "isholecomponent": null,
    "momrootid": null,
    "rotate": 0,
    "flip": null,
    "momformationnumber": null,
    "momformationcode": null,
    "create_date": "2026-04-11 16:55:02",
    "blList": null,
    "dataItemList": [
      {
        "id": "4f0c9f57-4a52-491c-9b4f-d5ba84f6581d",
        "type": "rect",
        "kongType": 0,
        "momkzjsketchid": null,
        "tip": "",
        "active": false,
        "momlefttiltdirection": 1,
        "momrighttiltdirection": 0,
        "momdesignlength": 6000,
        "momrequiredlength": 6000,
        "marginType": 1,
        "momleftmargin": 0,
        "momrightmargin": 0,
        "momuppermargin": 0,
        "momlowermargin": 0,
        "momrequirednumber": 14,
        "mombendingend": null,
        "momisbending": 0,
        "momdatumterminal": "左",
        "momoffsetdirection": "左",
        "momspacingside": null,
        "momindentationdistance": 6.6,
        "momslope": 0,
        "momsectiondistance": 48.1,
        "momflatsteelwidth": 10,
        "momweldingposition1": 0,
        "momweldingposition2": 0,
        "momweldingposition3": 0,
        "momweldingposition4": 0,
        "momweldingLeftLen": 0,
        "momweldingRightLen": 0,
        "momcolumnnumber": 33,
        "momlinenumber": 109,
        "points": [
          [
            0,
            0
          ],
          [
            909.0909090909091,
            0
          ],
          [
            909.0909090909091,
            84
          ],
          [
            25.984244967208355,
            84
          ]
        ],
        "action": [
          "copy",
          "delete",
          "top",
          "bottom"
        ],
        "copydata": [],
        "comments": null,
        "momflatsteelposition1": 0,
        "momflatsteelposition2": 0,
        "isGas": 0,
        "gasCode": 0,
        "gasColor": "",
        "momgascuttingflatsteel1": 0,
        "momgascuttingflatsteel2": 0,
        "momholenumber": 0,
        "holeInfoList": [],
        "weldingNumber": 0,
        "weldingRecordList": null,
        "momholeassemblyno": null,
        "kongLeftDistance": 0,
        "kongRightDistance": 0,
        "kongWidth": 0,
        "kongHeight": 0,
        "buttweldjointcount": 0,
        "isAssemblyPipe": 0,
        "material": {
          "mommaterial": "15CrMoG",
          "momdiameter": "38.1",
          "momwallthickness": "7",
          "label": "15CrMoG / φ38.1×7"
        },
        "momgraphdata": "{\"attrs\":{\"type\":\"rowgroup\",\"shapeType\":\"rect\",\"id\":\"4f0c9f57-4a52-491c-9b4f-d5ba84f6581d\",\"y\":109,\"x\":33,\"action\":[\"copy\",\"delete\",\"top\",\"bottom\"],\"zindex\":0,\"yzg\":\"\",\"draggable\":true,\"kongWidth\":0,\"kongHeight\":0,\"name\":\"object\"},\"className\":\"Group\",\"children\":[{\"attrs\":{\"tip\":\"\",\"isShape\":true,\"id\":\"4f0c9f57-4a52-491c-9b4f-d5ba84f6581d\",\"type\":\"rect\",\"points\":[0,0,909.0909090909091,0,909.0909090909091,84,25.984244967208355,84],\"closed\":true,\"stroke\":\"black\",\"fill\":\"#FFFFFFEF\"},\"className\":\"Line\"},{\"attrs\":{\"text\":\"L=6000(14根)\",\"id\":\"4f0c9f57-4a52-491c-9b4f-d5ba84f6581d\",\"x\":411.54398970170456,\"y\":36,\"fill\":\"black\",\"fontSize\":14,\"align\":\"center\"},\"className\":\"Text\"}]}",
        "yzg": "",
        "zindex": 0,
        "source": 0,
        "iscommonsection": 0,
        "isborrow": null,
        "hide": false,
        "isMerge": 0,
        "parentid": null,
        "version": null,
        "mompartorderplanid": "a40159f8-daab-46e5-bef8-c38e8f8c6b0c",
        "momjobnumber": "2025051901",
        "mompartdrawingno": "60S1121MX",
        "mompartdrawingname": "下部前墙水冷壁",
        "momcomponentdrawingno": "23S112-2-0",
        "momsmallscreenform": "6,4,4",
        "momsplicingscreenform": "6+4+4",
        "momflatsteellength": null,
        "momweldlength": null,
        "momgascuttingform": null,
        "momsketchno": null,
        "momsketchid": null,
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
        "momcomponentid": "e1782b9c-5f90-4adf-8ca3-0efc07082d87",
        "mompartname": "管屏",
        "momsplicingscreengroup": null,
        "momsplicingscreenorder": null,
        "momheadflatsteel": null,
        "momtailflatsteel": null,
        "momscreennumber": "1",
        "mommaterial": "15CrMoG",
        "momspecification": "φ38.1×7",
        "momhandwelding": null,
        "momrightsectiondistance": null,
        "momremark": null,
        "momflatsteelbearing": null,
        "momassemblysketch": null,
        "mommergematerials": null,
        "mommergenumber": null,
        "momby3": null,
        "momweldingattachmentid": null,
        "momassemblyattachmentid": null,
        "momassemblysketchid": null,
        "diagramfileup": null,
        "zpdiagramfileup": null,
        "momwallthickness": "7",
        "momdiameter": "38.1",
        "momholeinfo": null,
        "momcompilationstatus": null,
        "momdirection": 0,
        "isholecomponent": null,
        "momrootid": null,
        "rotate": 0,
        "flip": null,
        "momformationnumber": null,
        "momformationcode": null,
        "create_date": "2026-04-11 16:55:02",
        "blList": null,
        "dataItemList": [],
        "childList": null,
        "momby4": null,
        "totalbuttwelds": null,
        "zdhImageId": "6166a95c-6a8a-47cb-9c6b-0488bd489da3",
        "generalImageId": "9f286e31-fa47-4f0d-a39d-2de6a449ac18",
        "momform": null,
        "borrowweldid": null,
        "momby5": null,
        "momby6": null,
        "_id": "b05b2197-b809-427c-b1b0-ced9f2267f58",
        "shapeType": "rect",
        "y": -23,
        "x": 22,
        "draggable": true,
        "name": "object",
        "momdesignnumber": 14,
        "momblankinglength": 6000,
        "momconversionseq1": "",
        "momconversionseqnumber1": ""
      }
    ],
    "childList": null,
    "momby4": null,
    "totalbuttwelds": null,
    "zdhImageId": "94ea4a04-02d6-438a-b637-49c346b4517e",
    "generalImageId": "c5acdbf0-b9ad-4142-a2d8-fb83793078b1",
    "momform": null,
    "borrowweldid": null,
    "momby5": null,
    "momby6": null,
    "_id": "b05b2197-b809-427c-b1b0-ced9f2267f58",
    "shapeType": "rect",
    "y": -23,
    "x": 22,
    "draggable": true,
    "name": "object",
    "otherData": null
  },
  {
    "id": "ce21a987-dbff-447d-abc0-ccf55ec993ef",
    "type": "gasrect",
    "kongType": 0,
    "momkzjsketchid": null,
    "tip": "",
    "active": false,
    "momlefttiltdirection": 1,
    "momrighttiltdirection": 1,
    "momdesignlength": 6500,
    "momrequiredlength": 6540,
    "marginType": 1,
    "momleftmargin": 20,
    "momrightmargin": 0,
    "momuppermargin": 0,
    "momlowermargin": 0,
    "momrequirednumber": 14,
    "mombendingend": null,
    "momisbending": 0,
    "momdatumterminal": "左",
    "momoffsetdirection": "左",
    "momspacingside": null,
    "momindentationdistance": 6.6,
    "momslope": 0,
    "momsectiondistance": 49.1,
    "momflatsteelwidth": 11,
    "momweldingposition1": 340,
    "momweldingposition2": 340,
    "momweldingposition3": 260,
    "momweldingposition4": 1180,
    "momweldingLeftLen": 2200,
    "momweldingRightLen": 2220,
    "momcolumnnumber": 18,
    "momlinenumber": 40,
    "points": null,
    "action": [
      "copy",
      "delete",
      "top",
      "bottom"
    ],
    "copydata": [
      {
        "momrequiredlength": 1,
        "momlinenumber": 60,
        "momcolumnnumber": 113,
        "rotate": 0,
        "flip": 0,
        "momformationnumber": "",
        "momformationcode": "",
        "momgraphdata": "{\"attrs\":{\"type\":\"rowgroup\",\"shapeType\":\"gas\",\"id\":\"1079c112-3144-4b58-9b5f-b8d2ad8bdf56\",\"parent\":\"41393bd4-1222-4a92-a148-5f65df66af27\",\"y\":-296,\"x\":113,\"action\":[\"rotate\",\"delete\",\"flip\",\"top\",\"bottom\"],\"zindex\":0,\"yzg\":\"\",\"draggable\":true,\"kongWidth\":0,\"kongHeight\":0,\"name\":\"object\",\"visible\":false},\"className\":\"Group\",\"children\":[{\"attrs\":{\"tip\":\"\",\"isShape\":true,\"id\":\"1079c112-3144-4b58-9b5f-b8d2ad8bdf56\",\"type\":\"gas\",\"parent\":\"41393bd4-1222-4a92-a148-5f65df66af27\",\"points\":[0,0,990.909090909091,0,1016.8933358762994,84,25.984244967208355,84],\"closed\":true,\"stroke\":\"black\",\"fill\":\"#FFFFFFEF\"},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"扁钢位置1\",\"points\":[77.49939648235987,84,51.515151515151516,0],\"stroke\":\"#2196F3\",\"strokeWidth\":3,\"dash\":[5,2]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"扁钢位置1\",\"text\":\"340\",\"x\":55.49939648235987,\"y\":75,\"fill\":\"blue\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"焊接位置1\",\"points\":[51.515151515151516,0,77.49939648235987,84],\"stroke\":\"#8BC34A\",\"strokeWidth\":3,\"dash\":[]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"焊接位置1\",\"text\":\"340\",\"x\":29.515151515151516,\"y\":2,\"fill\":\"green\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"扁钢位置2\",\"points\":[965.3781843611479,84,939.3939393939395,0],\"stroke\":\"#2196F3\",\"strokeWidth\":3,\"dash\":[5,2]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"扁钢位置2\",\"text\":\"340\",\"x\":968.3781843611479,\"y\":75,\"fill\":\"blue\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"焊接位置2\",\"points\":[939.3939393939395,0,965.3781843611479,84],\"stroke\":\"#8BC34A\",\"strokeWidth\":3,\"dash\":[]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"焊接位置2\",\"text\":\"340\",\"x\":942.3939393939395,\"y\":2,\"fill\":\"green\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"气割线2800+2800\",\"points\":[424.24242424242425,0,450.22666920963263,84],\"stroke\":\"#F44336\",\"strokeWidth\":3,\"dash\":[5,2]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"气割线2800+2800\",\"text\":\" 气\",\"x\":427.24242424242425,\"y\":2,\"fill\":\"red\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"气割线2800+2800\",\"text\":\"割\",\"x\":453.22666920963263,\"y\":75,\"fill\":\"red\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"左焊接长度1\",\"text\":\"2200\",\"x\":169.12908963760793,\"y\":2,\"fill\":\"red\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"焊接位置3\",\"points\":[271.4387904217539,0,271.4387904217539,84],\"stroke\":\"#8BC34A\",\"strokeWidth\":3,\"dash\":[]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"焊接位置3\",\"text\":\"260\",\"x\":274.4387904217539,\"y\":2,\"fill\":\"green\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"右焊接长度1\",\"text\":\"2220\",\"x\":774.2121212121212,\"y\":2,\"fill\":\"red\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"焊接位置4\",\"points\":[603.030303030303,0,603.030303030303,84],\"stroke\":\"#8BC34A\",\"strokeWidth\":3,\"dash\":[]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"焊接位置4\",\"text\":\"1180\",\"x\":581.030303030303,\"y\":2,\"fill\":\"green\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"text\":\"L=6540(14根),第1段\",\"id\":\"1079c112-3144-4b58-9b5f-b8d2ad8bdf56\",\"x\":199.12908963760793,\"y\":35,\"fill\":\"black\",\"fontSize\":14,\"align\":\"center\"},\"className\":\"Text\"}]}",
        "iscommonsection": 1,
        "isborrow": null,
        "momby5": "23S112-3-5",
        "id": "74505151-c789-4f25-9384-17bc9af72291",
        "borrowweldid": "a40159f8-daab-46e5-bef8-c38e8f8c6b0c"
      },
      {
        "momrequiredlength": 2,
        "momlinenumber": 191,
        "momcolumnnumber": -172,
        "rotate": 0,
        "flip": 0,
        "momformationnumber": "",
        "momformationcode": "",
        "momgraphdata": "{\"attrs\":{\"type\":\"rowgroup\",\"shapeType\":\"gas\",\"id\":\"a2441089-bfaf-4206-a079-a3fd36a9593a\",\"parent\":\"41393bd4-1222-4a92-a148-5f65df66af27\",\"y\":191,\"x\":-172,\"action\":[\"rotate\",\"delete\",\"flip\",\"top\",\"bottom\"],\"zindex\":0,\"yzg\":\"\",\"draggable\":true,\"kongWidth\":0,\"kongHeight\":0,\"name\":\"object\"},\"className\":\"Group\",\"children\":[{\"attrs\":{\"tip\":\"\",\"isShape\":true,\"id\":\"a2441089-bfaf-4206-a079-a3fd36a9593a\",\"type\":\"gas\",\"parent\":\"41393bd4-1222-4a92-a148-5f65df66af27\",\"points\":[0,0,990.909090909091,0,1016.8933358762994,84,25.984244967208355,84],\"closed\":true,\"stroke\":\"black\",\"fill\":\"#FFFFFFEF\"},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"扁钢位置1\",\"points\":[77.49939648235987,84,51.515151515151516,0],\"stroke\":\"#2196F3\",\"strokeWidth\":3,\"dash\":[5,2]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"扁钢位置1\",\"text\":\"340\",\"x\":55.49939648235987,\"y\":75,\"fill\":\"blue\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"焊接位置1\",\"points\":[51.515151515151516,0,77.49939648235987,84],\"stroke\":\"#8BC34A\",\"strokeWidth\":3,\"dash\":[]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"焊接位置1\",\"text\":\"340\",\"x\":29.515151515151516,\"y\":2,\"fill\":\"green\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"扁钢位置2\",\"points\":[965.3781843611479,84,939.3939393939395,0],\"stroke\":\"#2196F3\",\"strokeWidth\":3,\"dash\":[5,2]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"扁钢位置2\",\"text\":\"340\",\"x\":968.3781843611479,\"y\":75,\"fill\":\"blue\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"焊接位置2\",\"points\":[939.3939393939395,0,965.3781843611479,84],\"stroke\":\"#8BC34A\",\"strokeWidth\":3,\"dash\":[]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"焊接位置2\",\"text\":\"340\",\"x\":942.3939393939395,\"y\":2,\"fill\":\"green\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"气割线2800+2800\",\"points\":[424.24242424242425,0,450.22666920963263,84],\"stroke\":\"#F44336\",\"strokeWidth\":3,\"dash\":[5,2]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"气割线2800+2800\",\"text\":\" 气\",\"x\":427.24242424242425,\"y\":2,\"fill\":\"red\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"气割线2800+2800\",\"text\":\"割\",\"x\":453.22666920963263,\"y\":75,\"fill\":\"red\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"左焊接长度1\",\"text\":\"2200\",\"x\":195.42424242424244,\"y\":2,\"fill\":\"red\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"焊接位置3\",\"points\":[271.4387904217539,0,271.4387904217539,84],\"stroke\":\"#8BC34A\",\"strokeWidth\":3,\"dash\":[]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"焊接位置3\",\"text\":\"260\",\"x\":274.4387904217539,\"y\":2,\"fill\":\"green\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"右焊接长度1\",\"text\":\"2220\",\"x\":748.7878787878789,\"y\":2,\"fill\":\"red\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"焊接位置4\",\"points\":[603.030303030303,0,603.030303030303,84],\"stroke\":\"#8BC34A\",\"strokeWidth\":3,\"dash\":[]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"焊接位置4\",\"text\":\"1180\",\"x\":581.030303030303,\"y\":2,\"fill\":\"green\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"text\":\"L=6540(14根),第2段\",\"id\":\"a2441089-bfaf-4206-a079-a3fd36a9593a\",\"x\":778.7878787878789,\"y\":35,\"fill\":\"black\",\"fontSize\":14,\"align\":\"center\"},\"className\":\"Text\"}]}",
        "iscommonsection": 1,
        "isborrow": null,
        "momby5": null,
        "id": "d324c750-8f34-4390-849e-462643cdde33",
        "borrowweldid": null
      }
    ],
    "comments": "",
    "momflatsteelposition1": 340,
    "momflatsteelposition2": 340,
    "isGas": 0,
    "gasCode": 0,
    "gasColor": "#67c23a",
    "momgascuttingflatsteel1": 260,
    "momgascuttingflatsteel2": 1180,
    "momholenumber": 0,
    "holeInfoList": null,
    "weldingNumber": 0,
    "weldingRecordList": null,
    "momholeassemblyno": null,
    "kongLeftDistance": 0,
    "kongRightDistance": 0,
    "kongWidth": 0,
    "kongHeight": 0,
    "buttweldjointcount": 0,
    "isAssemblyPipe": 0,
    "material": null,
    "momgraphdata": "{\"attrs\":{\"shapeType\":\"gasrect\",\"zindex\":0,\"id\":\"7a631fe7-62d3-49ce-8001-c56c48543deb\",\"x\":20,\"y\":20}}",
    "yzg": "",
    "zindex": 0,
    "source": 0,
    "iscommonsection": 1,
    "isborrow": null,
    "hide": false,
    "isMerge": 0,
    "parentid": null,
    "version": null,
    "mompartorderplanid": "a40159f8-daab-46e5-bef8-c38e8f8c6b0c",
    "momjobnumber": "2025051901",
    "mompartdrawingno": "60S1121MX",
    "mompartdrawingname": "下部前墙水冷壁",
    "momcomponentdrawingno": "23S112-2-0",
    "momsmallscreenform": "6,4,4",
    "momsplicingscreenform": "6+4+4",
    "momflatsteellength": null,
    "momweldlength": null,
    "momgascuttingform": "2400+2800",
    "momsketchno": null,
    "momsketchid": null,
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
    "momcomponentid": "e1782b9c-5f90-4adf-8ca3-0efc07082d87",
    "mompartname": "管屏",
    "momsplicingscreengroup": null,
    "momsplicingscreenorder": null,
    "momheadflatsteel": null,
    "momtailflatsteel": null,
    "momscreennumber": "1",
    "mommaterial": "15CrMoG",
    "momspecification": "φ38.1×7",
    "momhandwelding": null,
    "momrightsectiondistance": null,
    "momremark": null,
    "momflatsteelbearing": null,
    "momassemblysketch": null,
    "mommergematerials": null,
    "mommergenumber": null,
    "momby3": null,
    "momweldingattachmentid": null,
    "momassemblyattachmentid": null,
    "momassemblysketchid": null,
    "diagramfileup": null,
    "zpdiagramfileup": null,
    "momwallthickness": "7",
    "momdiameter": "38.1",
    "momholeinfo": null,
    "momcompilationstatus": null,
    "momdirection": 0,
    "isholecomponent": null,
    "momrootid": null,
    "rotate": 0,
    "flip": null,
    "momformationnumber": null,
    "momformationcode": null,
    "create_date": "2026-04-11 16:55:02",
    "blList": null,
    "dataItemList": [
      {
        "id": "41393bd4-1222-4a92-a148-5f65df66af27",
        "type": "gasrect",
        "kongType": 0,
        "momkzjsketchid": null,
        "tip": "",
        "active": false,
        "momlefttiltdirection": 1,
        "momrighttiltdirection": 1,
        "momdesignlength": 6500,
        "momrequiredlength": 6540,
        "marginType": 1,
        "momleftmargin": 20,
        "momrightmargin": 0,
        "momuppermargin": 0,
        "momlowermargin": 0,
        "momrequirednumber": 14,
        "mombendingend": null,
        "momisbending": 0,
        "momdatumterminal": "左",
        "momoffsetdirection": "左",
        "momspacingside": null,
        "momindentationdistance": 6.6,
        "momslope": 0,
        "momsectiondistance": 49.1,
        "momflatsteelwidth": 11,
        "momweldingposition1": 340,
        "momweldingposition2": 340,
        "momweldingposition3": 260,
        "momweldingposition4": 1180,
        "momweldingLeftLen": 2200,
        "momweldingRightLen": 2220,
        "momcolumnnumber": 18,
        "momlinenumber": -21,
        "points": [
          [
            0,
            0
          ],
          [
            990.909090909091,
            0
          ],
          [
            1016.8933358762994,
            84
          ],
          [
            25.984244967208355,
            84
          ]
        ],
        "action": [
          "copy",
          "delete",
          "top",
          "bottom"
        ],
        "copydata": [
          {
            "momrequiredlength": 1,
            "momlinenumber": -296,
            "momcolumnnumber": 113,
            "rotate": 0,
            "flip": 0,
            "momformationnumber": "",
            "momformationcode": "",
            "momgraphdata": "{\"attrs\":{\"type\":\"rowgroup\",\"shapeType\":\"gas\",\"id\":\"1079c112-3144-4b58-9b5f-b8d2ad8bdf56\",\"parent\":\"41393bd4-1222-4a92-a148-5f65df66af27\",\"y\":-296,\"x\":113,\"action\":[\"rotate\",\"delete\",\"flip\",\"top\",\"bottom\"],\"zindex\":0,\"yzg\":\"\",\"draggable\":true,\"kongWidth\":0,\"kongHeight\":0,\"name\":\"object\",\"visible\":false},\"className\":\"Group\",\"children\":[{\"attrs\":{\"tip\":\"\",\"isShape\":true,\"id\":\"1079c112-3144-4b58-9b5f-b8d2ad8bdf56\",\"type\":\"gas\",\"parent\":\"41393bd4-1222-4a92-a148-5f65df66af27\",\"points\":[0,0,990.909090909091,0,1016.8933358762994,84,25.984244967208355,84],\"closed\":true,\"stroke\":\"black\",\"fill\":\"#FFFFFFEF\"},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"扁钢位置1\",\"points\":[77.49939648235987,84,51.515151515151516,0],\"stroke\":\"#2196F3\",\"strokeWidth\":3,\"dash\":[5,2]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"扁钢位置1\",\"text\":\"340\",\"x\":55.49939648235987,\"y\":75,\"fill\":\"blue\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"焊接位置1\",\"points\":[51.515151515151516,0,77.49939648235987,84],\"stroke\":\"#8BC34A\",\"strokeWidth\":3,\"dash\":[]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"焊接位置1\",\"text\":\"340\",\"x\":29.515151515151516,\"y\":2,\"fill\":\"green\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"扁钢位置2\",\"points\":[965.3781843611479,84,939.3939393939395,0],\"stroke\":\"#2196F3\",\"strokeWidth\":3,\"dash\":[5,2]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"扁钢位置2\",\"text\":\"340\",\"x\":968.3781843611479,\"y\":75,\"fill\":\"blue\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"焊接位置2\",\"points\":[939.3939393939395,0,965.3781843611479,84],\"stroke\":\"#8BC34A\",\"strokeWidth\":3,\"dash\":[]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"焊接位置2\",\"text\":\"340\",\"x\":942.3939393939395,\"y\":2,\"fill\":\"green\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"气割线2800+2800\",\"points\":[424.24242424242425,0,450.22666920963263,84],\"stroke\":\"#F44336\",\"strokeWidth\":3,\"dash\":[5,2]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"气割线2800+2800\",\"text\":\" 气\",\"x\":427.24242424242425,\"y\":2,\"fill\":\"red\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"气割线2800+2800\",\"text\":\"割\",\"x\":453.22666920963263,\"y\":75,\"fill\":\"red\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"左焊接长度1\",\"text\":\"2200\",\"x\":169.12908963760793,\"y\":2,\"fill\":\"red\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"焊接位置3\",\"points\":[271.4387904217539,0,271.4387904217539,84],\"stroke\":\"#8BC34A\",\"strokeWidth\":3,\"dash\":[]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"焊接位置3\",\"text\":\"260\",\"x\":274.4387904217539,\"y\":2,\"fill\":\"green\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"右焊接长度1\",\"text\":\"2220\",\"x\":774.2121212121212,\"y\":2,\"fill\":\"red\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"焊接位置4\",\"points\":[603.030303030303,0,603.030303030303,84],\"stroke\":\"#8BC34A\",\"strokeWidth\":3,\"dash\":[]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"焊接位置4\",\"text\":\"1180\",\"x\":581.030303030303,\"y\":2,\"fill\":\"green\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"text\":\"L=6540(14根),第1段\",\"id\":\"1079c112-3144-4b58-9b5f-b8d2ad8bdf56\",\"x\":199.12908963760793,\"y\":35,\"fill\":\"black\",\"fontSize\":14,\"align\":\"center\"},\"className\":\"Text\"}]}",
            "iscommonsection": 1,
            "isborrow": null,
            "momby5": "23S112-3-5",
            "id": "74505151-c789-4f25-9384-17bc9af72291",
            "borrowweldid": "a40159f8-daab-46e5-bef8-c38e8f8c6b0c"
          },
          {
            "momrequiredlength": 2,
            "momlinenumber": 191,
            "momcolumnnumber": -172,
            "rotate": 0,
            "flip": 0,
            "momformationnumber": "",
            "momformationcode": "",
            "momgraphdata": "{\"attrs\":{\"type\":\"rowgroup\",\"shapeType\":\"gas\",\"id\":\"a2441089-bfaf-4206-a079-a3fd36a9593a\",\"parent\":\"41393bd4-1222-4a92-a148-5f65df66af27\",\"y\":191,\"x\":-172,\"action\":[\"rotate\",\"delete\",\"flip\",\"top\",\"bottom\"],\"zindex\":0,\"yzg\":\"\",\"draggable\":true,\"kongWidth\":0,\"kongHeight\":0,\"name\":\"object\"},\"className\":\"Group\",\"children\":[{\"attrs\":{\"tip\":\"\",\"isShape\":true,\"id\":\"a2441089-bfaf-4206-a079-a3fd36a9593a\",\"type\":\"gas\",\"parent\":\"41393bd4-1222-4a92-a148-5f65df66af27\",\"points\":[0,0,990.909090909091,0,1016.8933358762994,84,25.984244967208355,84],\"closed\":true,\"stroke\":\"black\",\"fill\":\"#FFFFFFEF\"},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"扁钢位置1\",\"points\":[77.49939648235987,84,51.515151515151516,0],\"stroke\":\"#2196F3\",\"strokeWidth\":3,\"dash\":[5,2]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"扁钢位置1\",\"text\":\"340\",\"x\":55.49939648235987,\"y\":75,\"fill\":\"blue\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"焊接位置1\",\"points\":[51.515151515151516,0,77.49939648235987,84],\"stroke\":\"#8BC34A\",\"strokeWidth\":3,\"dash\":[]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"焊接位置1\",\"text\":\"340\",\"x\":29.515151515151516,\"y\":2,\"fill\":\"green\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"扁钢位置2\",\"points\":[965.3781843611479,84,939.3939393939395,0],\"stroke\":\"#2196F3\",\"strokeWidth\":3,\"dash\":[5,2]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"扁钢位置2\",\"text\":\"340\",\"x\":968.3781843611479,\"y\":75,\"fill\":\"blue\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"焊接位置2\",\"points\":[939.3939393939395,0,965.3781843611479,84],\"stroke\":\"#8BC34A\",\"strokeWidth\":3,\"dash\":[]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"焊接位置2\",\"text\":\"340\",\"x\":942.3939393939395,\"y\":2,\"fill\":\"green\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"气割线2800+2800\",\"points\":[424.24242424242425,0,450.22666920963263,84],\"stroke\":\"#F44336\",\"strokeWidth\":3,\"dash\":[5,2]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"气割线2800+2800\",\"text\":\" 气\",\"x\":427.24242424242425,\"y\":2,\"fill\":\"red\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"气割线2800+2800\",\"text\":\"割\",\"x\":453.22666920963263,\"y\":75,\"fill\":\"red\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"左焊接长度1\",\"text\":\"2200\",\"x\":195.42424242424244,\"y\":2,\"fill\":\"red\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"焊接位置3\",\"points\":[271.4387904217539,0,271.4387904217539,84],\"stroke\":\"#8BC34A\",\"strokeWidth\":3,\"dash\":[]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"焊接位置3\",\"text\":\"260\",\"x\":274.4387904217539,\"y\":2,\"fill\":\"green\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"右焊接长度1\",\"text\":\"2220\",\"x\":748.7878787878789,\"y\":2,\"fill\":\"red\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"tip\":\"焊接位置4\",\"points\":[603.030303030303,0,603.030303030303,84],\"stroke\":\"#8BC34A\",\"strokeWidth\":3,\"dash\":[]},\"className\":\"Line\"},{\"attrs\":{\"tip\":\"焊接位置4\",\"text\":\"1180\",\"x\":581.030303030303,\"y\":2,\"fill\":\"green\",\"fontSize\":10,\"align\":\"center\"},\"className\":\"Text\"},{\"attrs\":{\"text\":\"L=6540(14根),第2段\",\"id\":\"a2441089-bfaf-4206-a079-a3fd36a9593a\",\"x\":778.7878787878789,\"y\":35,\"fill\":\"black\",\"fontSize\":14,\"align\":\"center\"},\"className\":\"Text\"}]}",
            "iscommonsection": 1,
            "isborrow": null,
            "momby5": null,
            "id": "d324c750-8f34-4390-849e-462643cdde33",
            "borrowweldid": null
          }
        ],
        "comments": null,
        "momflatsteelposition1": 340,
        "momflatsteelposition2": 340,
        "isGas": 0,
        "gasCode": 0,
        "gasColor": "#67c23a",
        "momgascuttingflatsteel1": 260,
        "momgascuttingflatsteel2": 1180,
        "momholenumber": 0,
        "holeInfoList": null,
        "weldingNumber": 0,
        "weldingRecordList": null,
        "momholeassemblyno": null,
        "kongLeftDistance": 0,
        "kongRightDistance": 0,
        "kongWidth": 0,
        "kongHeight": 0,
        "buttweldjointcount": 0,
        "isAssemblyPipe": 0,
        "material": {
          "mommaterial": "15CrMoG",
          "momdiameter": "38.1",
          "momwallthickness": "7",
          "label": "15CrMoG / φ38.1×7"
        },
        "momgraphdata": {
          "attrs": {
            "shapeType": "gasrect",
            "zindex": 0,
            "id": "7a631fe7-62d3-49ce-8001-c56c48543deb",
            "x": 20,
            "y": 20
          }
        },
        "yzg": "",
        "zindex": 0,
        "source": 0,
        "iscommonsection": 1,
        "isborrow": null,
        "hide": false,
        "isMerge": 0,
        "parentid": null,
        "version": null,
        "mompartorderplanid": "a40159f8-daab-46e5-bef8-c38e8f8c6b0c",
        "momjobnumber": "2025051901",
        "mompartdrawingno": "60S1121MX",
        "mompartdrawingname": "下部前墙水冷壁",
        "momcomponentdrawingno": "23S112-2-0",
        "momsmallscreenform": "6,4,4",
        "momsplicingscreenform": "6+4+4",
        "momflatsteellength": null,
        "momweldlength": null,
        "momgascuttingform": "2800+2800",
        "momsketchno": null,
        "momsketchid": null,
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
        "momcomponentid": "e1782b9c-5f90-4adf-8ca3-0efc07082d87",
        "mompartname": "管屏",
        "momsplicingscreengroup": null,
        "momsplicingscreenorder": null,
        "momheadflatsteel": null,
        "momtailflatsteel": null,
        "momscreennumber": "1",
        "mommaterial": "15CrMoG",
        "momspecification": "φ38.1×7",
        "momhandwelding": null,
        "momrightsectiondistance": null,
        "momremark": null,
        "momflatsteelbearing": null,
        "momassemblysketch": null,
        "mommergematerials": null,
        "mommergenumber": null,
        "momby3": null,
        "momweldingattachmentid": null,
        "momassemblyattachmentid": null,
        "momassemblysketchid": null,
        "diagramfileup": null,
        "zpdiagramfileup": null,
        "momwallthickness": "7",
        "momdiameter": "38.1",
        "momholeinfo": null,
        "momcompilationstatus": null,
        "momdirection": 0,
        "isholecomponent": null,
        "momrootid": null,
        "rotate": 0,
        "flip": null,
        "momformationnumber": null,
        "momformationcode": null,
        "create_date": "2026-04-11 16:55:02",
        "blList": null,
        "dataItemList": [],
        "childList": null,
        "momby4": null,
        "totalbuttwelds": null,
        "zdhImageId": "23546df4-ec40-43c2-a7ec-45a82d063347",
        "generalImageId": "9f286e31-fa47-4f0d-a39d-2de6a449ac18",
        "momform": null,
        "borrowweldid": "a40159f8-daab-46e5-bef8-c38e8f8c6b0c",
        "momby5": "23S112-3-5",
        "momby6": null,
        "_id": "ce21a987-dbff-447d-abc0-ccf55ec993ef",
        "shapeType": "gasrect",
        "x": 20,
        "y": 20,
        "gasTop": 2800,
        "gasTopLen": 2800,
        "gasBottom": 2800,
        "gasBottomLen": 2800,
        "offsetX": 1415.1515151515152,
        "offsetY": 84,
        "momdesignnumber": 14,
        "momblankinglength": 6540,
        "momconversionseq1": "",
        "momconversionseqnumber1": ""
      }
    ],
    "childList": null,
    "momby4": null,
    "totalbuttwelds": null,
    "zdhImageId": "09eb5b33-ee93-4864-beba-8bbe3798e2ef",
    "generalImageId": "c5acdbf0-b9ad-4142-a2d8-fb83793078b1",
    "momform": null,
    "borrowweldid": "a40159f8-daab-46e5-bef8-c38e8f8c6b0c",
    "momby5": "23S112-3-5",
    "momby6": null,
    "_id": "ce21a987-dbff-447d-abc0-ccf55ec993ef",
    "shapeType": "gasrect",
    "x": 20,
    "y": 20,
    "gasTop": 2800,
    "gasTopLen": 2800,
    "gasBottom": 2800,
    "gasBottomLen": 2800,
    "offsetX": 1415.1515151515152,
    "offsetY": 84,
    "otherData": null
  }
];
  liaoDanTestVisible.value = true;
  nextTick(() => {
    if (LiaoDanTestRef.value) {
      LiaoDanTestRef.value.initKonva();
    }
  })
}

let collapse = ref(false);// 折叠
const visible = ref(false);
let formData = reactive({
  ip: "",
  rule: "",
  token: "",
  global: 0,
})
// 字段配置
const CloumnConf = [
  {
    label: "关键字符",
    prop: "rule"
  }, {
    label: "转发地址",
    prop: "ip"
  }, {
    label: "全局模式",
    prop: "g",
    format: (...data: any[]) => data[2] === 0 ? "否" : "是"
  }, {
    label: "操作",
    prop: "g",
    slot: "act_slot"
  }
]
// 按钮禁用
const addRuleAble = computed(() => {
  return formData.ip === "" || formData.rule === ""
})
// 表格
const tableData = ref<{ ip: string, rule: string, g: number }[]>([]);
let search = ref('');

const RouteList = computed(() => routes.filter((item, index, arr) => search.value === '' || item.meta.title.includes(search.value)))

// 表单形式传参
function printCode() {
  const str = '{"T1":"22a11ca8-b463-439c-bf98-7299bee0f49a","T2":"管段","T3":"","T4":780,"T5":"42","T6":"8","T7":"112233"}';
  const printStr = "工号:112233 部件图号:null 零件图号:null 材质:12Cr1MoVG 外径:42 壁厚:8 数量:246 左坡口:null 左磨光:null 左内镗:null"
  axios.post("/printer/printTextAlign", JSON.stringify({
    flag: false,
    align: 1,
    width: 300,
    height: 300,
    str,
    printStr,
  }), {
    headers: { "Content-Type": "multipart/form-data;" }
  })
  // $post("/printer/printQRWithContent", {
  //   flag: false,
  //   align: 1,
  //   width: 300,
  //   height: 300,
  //   str,
  //   printStr,
  // },{},{
  //   headers:{"Content-Type":"multipart/form-data;"}
  // }).then(res => {
  //   console.log('res=>',res);
  //   ElNotification.success('打印二维码成功')
  // })

}

const service = axios.create({
  // 请求URL公共部分 
  // baseURL: import.meta.env.VITE_APP_BASE_URL,
  timeout: 600000,
});


function inputTest() {
  const form = new FormData();
  form.append("fileId", "697924563647905792");
  service.post("/test/com.dec.rnd.nplm.rest.downloadFileByFileId", form, {
    headers: {
      'Content-Type': 'application/octet-stream',
      ...{
        "ClientId": "com.dec.mfg.mom",
        "OperationCode": "com.dec.rnd.nplm.rest.downloadFileByFileId",
      },
      "Content-Disposition":""
    },
    responseType: 'blob',
  }).then( async res => { 
    let data:any = res.data;
    const blob = new Blob([data])
    saveAs(blob, "test.pdf")
  })

  // download('/test/com.dec.rnd.nplm.rest.downloadFileByFileId', "test", {
  //   "fileId":"697924563647905792"
  // },{
  //     "ClientId": "com.dec.mfg.mom",
  //     "OperationCode":"com.dec.rnd.nplm.rest.downloadFileByFileId",
  //   })
}

function logonOut() {
  $post("/api/runtime/sys/v1.0/logout", {}).then(() => {
    ElNotification.success('退出成功');
    // Cookies.remove('tbccookie');
    // Cookies.remove('igixserver');
    // Cookies.remove('caf_web_session');
    fetch("/logout", { method: "POST" }).then(() => {
      window.location.replace("https://passport.dongfang.com/logout?service=https://i.dongfang.com/login.html")
    }).catch(() => {
      window.location.replace("https://passport.dongfang.com/logout?service=https://i.dongfang.com/login.html")
    })
  })
}


// 预览
const previewVisible = ref(false);
const fileUrl = ref('');
const fileId = ref('');
function Preview(row:any) {
  fileUrl.value = "/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/" + fileId.value;
  previewVisible.value = true;
}
// 设置参数
function setConf() {
  let repeat = false;
  tableData.value.forEach((item) => {
    if (item.rule === formData.rule) {
      item.ip = formData.ip.trim();
      item.g = formData.global;
      repeat = true;
    }
  });
  if (!repeat) {
    tableData.value.unshift({
      rule: formData.rule.trim(),
      ip: formData.ip.trim(),
      g: formData.global
    });
  }
  cache.local.setJSON("proxyConf", tableData.value);
  formData.ip = "";
  formData.rule = "";
}
function setToken(){
  cache.session.set("caf_web_session", formData.token.trim());
}
// 获取参数
function getConf() {
  let arr = cache.local.getJSON("proxyConf");
  let token = cache.local.get("caf_web_session");
  if (token !== null) {
    formData.token = token;
  }
  if (Array.isArray(arr)) {
    tableData.value = arr;
  } else {
    ElNotification.error("获取配置缓存失败！")
  }
}
// 移除参数
function removeConf(i: number) {
  tableData.value.splice(i, 1)
  cache.local.setJSON("proxyConf", tableData.value);
}
// 置顶
function topConf(i: number) {
  const rule = tableData.value.splice(i, 1)
  tableData.value.unshift(...rule);
  cache.local.setJSON("proxyConf", tableData.value);
}
// 打开参数配置
function openConf() {
  getConf();
  visible.value = true;
}

</script>

<style lang='scss'>
#menuPage {
  font-size: 20px;
  height: 100vh;
  background-color: #f2f6fc;
  color: #a0cfff;
  display: flex;
  flex-direction: column;
  justify-content: center;

  .head-demo {
    padding: 10px 0;
    background-color: #013367;

    >.ysbt {
      font-size: 50px;
      text-align: center;
      padding-left: 0;
      font-weight: bold;
      color: #FFFFFF;
      background: linear-gradient(0deg, #59C8FF 0%, #FAFEFF 100%);
      background-clip: text;
      -webkit-text-fill-color: transparent;
    }
  }

  .el-menu-item {
    border-bottom: 1px solid #e4e7ed;
  }

  .contain {
    width: 100%;
    height: 100%;
    overflow: hidden;
    margin: 0 auto;
    border: 1px solid #999;
    border-radius: 2px;
    display: flex;
    justify-content: left;

    .menu-demo {
      width: 300px;
      overflow: auto;
      background-color: #324057;
      transition: 0.6s;

      .menu-demo-search {
        // background-color: #F0F0F1;
        margin: 0;
        padding: 7px 15px;
      }

      .el-menu-item {
        background-color: #003c7a;
        border-top: rgba(216, 216, 216, 0.1) 1px solid;
      }

      .el-menu-item:hover {
        background-color: #124d8b !important;
      }

      .el-menu-item:first-child {
        border-top: none;
      }

      .el-submenu__title {
        font-size: 16px;
        color: rgba(216, 216, 216, 0);
      }

      .el-menu-item {
        background-color: #013367;
        // color: #f0ffff;
      }

      .el-menu-item.is-active {
        color: #f0ffff;
        text-indent: 0.2rem;
        background-color: #124d8b;
      }
    }

    .close-menu-vertical-demo {
      width: 0;
      overflow: hidden;
    }

    .test-demo {
      width: 100%;
      height: 100%;
      overflow: auto;
      padding: 10px 0;
      background-color: #fafafa;
      text-align: left;

      .btn-group {
        padding-left: 10px;
      }
    }
  }

  .conf-table {
    height: 50vh;
  }
}
</style>