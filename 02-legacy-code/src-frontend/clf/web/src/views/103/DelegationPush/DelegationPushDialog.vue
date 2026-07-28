<template>
  <div>
    <modals ref="modal" :button_show="false" modal_title="探伤委托推送-明细" save_title="保 存" @cancellation="cancellation"
      top="4vh" modal_width="95%" @save="saveclick">
      <el-tabs v-model="activeName" @tab-click="handleClick">
        <el-tab-pane label="管子对接焊" name="6"></el-tab-pane>
        <el-tab-pane label="固定焊探伤委托" name="1"></el-tab-pane>
        <el-tab-pane label="附件焊缝" name="2"></el-tab-pane>
        <el-tab-pane label="成排弯" name="3"></el-tab-pane>
        <el-tab-pane label="火工弯" name="4"></el-tab-pane>
        <el-tab-pane label="绕焊" name="5"></el-tab-pane>
      </el-tabs>
      <div class="fl" style="width: 100%;padding-bottom: 10px;">
        <div class="flex">
          <el-form :model="detailform" label-width="100px" class="fx fx-warp" @submit.native.prevent>
            <div style="padding-right: 15px">
              零件图号
              <el-input style="width: 160px" v-model="detailform.pdrawingnumber" clearable
                @keyup.enter.native="submit_change" placeholder="部件图号" size="mini"></el-input>
            </div>
          </el-form>
          <el-button size="mini" @click="submit_change">筛选</el-button>
          <el-button size="mini" :disabled="detailSelectData.length == 0" @click="issuechange">下发</el-button>
        </div>
        <div class="flex" style="align-items: center;">
          <div>探伤方法：</div>
          <el-select size="mini" filterable clearable multiple collapse-tags v-model="updateform.flawtype">
            <el-option v-for="(item, indekey) in tsfsList" :key="item.momTsMethod" :label="item.momTsMethod"
              :value="item.momTsMethod">
            </el-option>
          </el-select>
          <div style="padding-left: 10px;">检验标准：</div>
          <el-select filterable multiple collapse-tags clearable v-model="updateform.qcstandardname" size="mini"
            placeholder="检验标准">
            <el-option v-for="opt in tsbzList" :key="opt.id" :label="opt.momLLevelCode" :value="opt.id"></el-option>
          </el-select>
          <el-button style="margin-left: 10px;" size="mini" :disabled="detailSelectData.length==0" @click="batchmodify">批量修改</el-button>
        </div>

      </div>
      <!-- 固定焊探伤委托  -->
      <div v-if="activeName == 1">
        <el-table :data="detailData" :border="true" key="table1" :height="tableHeight3" ref="multipleTable1"
          :row-key="getRowKeys" :tree-props="{ children: 'none' }" :header-cell-style="tableHeaderColor"
          @expand-change="handleExpandChange" @selection-change="handleSelectionChange"
          header-row-class-name="table-title" stripe>
          <el-table-column width="45"  align="center" type="selection" />
          <el-table-column align="center"  type="index" width="50" label="序号"></el-table-column>
          <el-table-column align="center" label="展开" width="60" type="expand">
            <template slot-scope="scope">
              <div v-if="activeName == '1'" style="padding: 0 1px; width: 100%; box-sizing: border-box; overflow: hidden;">
                <el-table height="200px" header-row-class-name="table-title" stripe highlight-current-row hover
                  :header-cell-style="tableHeaderColor"
                  :data="Array.isArray(scope.row?.children) ? scope.row.children : []">
                  <el-table-column align="center" type="index" width="50" label="序号"></el-table-column>
                  <el-table-column align="center" prop="momweldcode" width="150" label="焊缝编号"></el-table-column>
                  <el-table-column align="center" prop="groove" width="150" label="坡口形式" v-if="activeName === '1'">
                    <template slot-scope="scope">{{ scope.row.groove || 'V' }}</template>
                  </el-table-column>
                  <el-table-column align="center" prop="momComponentDrawNo" width="150" label="检验结果">
                    <template slot-scope="scope">
                      <el-tag size="mini" v-if="scope.row.qualified == 0" type="success" effect="dark">合格</el-tag>
                      <el-tag size="mini" v-else-if="scope.row.qualified == 1" type="danger" effect="dark">不合格</el-tag>
                      <el-tag size="mini" v-else type="info" effect="dark">未检验</el-tag>
                    </template>
                  </el-table-column>
                  <el-table-column align="center" prop="" width="150" label="探伤方法"></el-table-column>
                  <el-table-column align="center" prop="" width="150" label="返修次数"></el-table-column>
                  <el-table-column align="center" prop="" width="150" label="缺陷类型"></el-table-column>
                  <el-table-column align="center" prop="" width="150" label="缺陷尺寸"></el-table-column>
                </el-table>
              </div>
            </template>
          </el-table-column>

          <el-table-column align="center" label="零件图号" width="120" prop="pdrawingnumber" resizable>
            <template slot-scope="scope">
              {{ scope.row.pdrawingnumber || '-' }}
            </template>
          </el-table-column>
          <el-table-column align="center" label="批次号" width="120" prop="momby2" resizable>
            <template slot-scope="scope">
              {{ scope.row.momby2 || '-' }}
            </template>
          </el-table-column>
          <el-table-column align="center" label="下发状态" width="120" prop="delegateissue" resizable>
            <template slot-scope="scope">
              <el-tag size="mini" v-if="scope.row.delegateissue == 0 || scope.row.delegateissue == null" type="info"
                effect="dark">未下发</el-tag>
              <el-tag size="mini" v-else type="success" effect="dark">已下发</el-tag>
            </template>
          </el-table-column>
          <el-table-column align="center" label="母材材质" width="120" prop="basemetal" resizable>
            <template slot-scope="scope">{{ scope.row.basemetal || '-' }}</template>
          </el-table-column>
          <el-table-column align="center" label="母材外径" width="120" prop="basemetaldiameter" resizable>
            <template slot-scope="scope">{{ scope.row.basemetaldiameter || '-' }}</template>
          </el-table-column>
          <el-table-column align="center" label="母材壁厚" width="120" prop="basemetalthickness" resizable>
            <template slot-scope="scope">{{ scope.row.basemetalthickness || '-' }}</template>
          </el-table-column>
          <el-table-column align="center" label="子材材质" width="120" prop="sonmetal" resizable>
            <template slot-scope="scope">{{ scope.row.sonmetal || scope.row.basemetal }}</template>
          </el-table-column>
          <el-table-column align="center" label="子材外径" width="120" prop="sonmetaldiameter" resizable>
            <template slot-scope="scope">{{ scope.row.sonmetaldiameter || scope.row.basemetaldiameter }}</template>
          </el-table-column>
          <el-table-column align="center" label="子材壁厚" width="120" prop="sonmetalthickness" resizable>
            <template slot-scope="scope">{{ scope.row.sonmetalthickness || scope.row.basemetalthickness }}</template>
          </el-table-column>
          <el-table-column align="center" label="焊接方法" width="200" prop="weldingmethod" resizable>
            <template slot-scope="scope">
              <el-select size="mini" style="width:98%" filterable collapse-tags clearable multiple
                v-model="scope.row.weldingmethod">
                <el-option v-for="(item, indekey) in hjffList" :key="item.id" :label="item.momWeldMethodName"
                  :value="item.id">
                </el-option>
              </el-select>
            </template>
          </el-table-column>
          <el-table-column align="center" label="探伤节点" width="120" prop="flawnode" resizable>
            <template slot-scope="scope">{{ scope.row.flawnode || '-' }}</template>
          </el-table-column>
          <el-table-column align="center" label="探伤方法" width="220" prop="flawtype" resizable>
            <template slot-scope="scope">
              <el-select size="mini" style="width:98%" filterable clearable multiple
                @change="(newVal) => flawtypehandleChange(scope.row, newVal)" v-model="scope.row.flawtype">
                <el-option v-for="(item, indekey) in tsfsList" :key="item.momTsMethod" :label="item.momTsMethod"
                  :value="item.momTsMethod">
                </el-option>
              </el-select>
            </template>
          </el-table-column>
          <el-table-column align="center" label="探伤表单" width="140" show-overflow-tooltip prop="qcformtemplatename"
            resizable>
            <template slot-scope="scope">{{ scope.row.qcformtemplatename || '-' }}</template>
          </el-table-column>
          <el-table-column align="center" label="检验标准" width="250" show-overflow-tooltip prop="qcstandardname"
            resizable>
            <template slot-scope="scope">
              <el-select filterable multiple style="width: 98%" clearable v-model="scope.row.qcstandardname" size="mini"
                placeholder="检验标准">
                <el-option v-for="opt in tsbzList" :key="opt.id" :label="opt.momLLevelCode" :value="opt.id"></el-option>
              </el-select>
            </template>
          </el-table-column>
          <!-- <el-table-column align="center" label="总焊缝数" width="120" prop="totalnum" resizable></el-table-column> -->
        </el-table>
        <!-- <div style="width:100%;padding-top: 10px;display: flex;justify-content: flex-end">
            <el-pagination :total="isPagination.total"  :current-page="isPagination.pageNumber"
              :page-sizes="isPagination.pageSizeOptions" :page-size="isPagination.pageSize" :small="true"
              @size-change="(e) => handlePageSize(e)" @current-change="(e) => handlePageNumber(e)"
              layout="total, sizes, prev, pager, next" background></el-pagination>
          </div> -->
      </div>
      <!-- 附件焊缝 -->
      <div v-if="activeName == 2">
        <el-table :data="detailData"  key="table2" :border="true" :height="tableHeight2" ref="multipleTable2"
          :header-cell-style="tableHeaderColor" @selection-change="handleSelectionChange"
          header-row-class-name="table-title" stripe>
          <el-table-column width="45" fixed="left" align="center" type="selection" />
          <el-table-column align="center" fixed="left" type="index" width="50" label="序号"></el-table-column>

          <el-table-column align="center" label="零件图号" width="120" prop="pdrawingnumber" resizable>
            <template slot-scope="scope">
              {{ scope.row.pdrawingnumber || '-' }}
            </template>
          </el-table-column>
          <el-table-column align="center" label="批次号" width="120" prop="momby2" resizable>
            <template slot-scope="scope">
              {{ scope.row.momby2 || '-' }}
            </template>
          </el-table-column>
          <el-table-column align="center" label="焊缝名称" width="120" prop="weldtypename" resizable>
            <template slot-scope="scope">
              {{ scope.row.weldtypename || '-' }}
            </template>
          </el-table-column>
          <el-table-column align="center" label="下发状态" width="120" prop="delegateissue" resizable>
            <template slot-scope="scope">
              <el-tag size="mini" v-if="scope.row.delegateissue == 0 || scope.row.delegateissue == null" type="info"
                effect="dark">未下发</el-tag>
              <el-tag size="mini" v-else type="success" effect="dark">已下发</el-tag>
            </template>
          </el-table-column>
          <el-table-column align="center" label="母材材质" width="120" prop="basemetal" resizable>
            <template slot-scope="scope">{{ scope.row.basemetal || '-' }}</template>
          </el-table-column>
          <el-table-column align="center" label="母材外径" width="120" prop="basemetaldiameter" resizable>
            <template slot-scope="scope">{{ scope.row.basemetaldiameter || '-' }}</template>
          </el-table-column>
          <el-table-column align="center" label="母材壁厚" width="120" prop="basemetalthickness" resizable>
            <template slot-scope="scope">{{ scope.row.basemetalthickness || '-' }}</template>
          </el-table-column>
          <el-table-column align="center" label="子材材质" width="120" prop="sonmetal" resizable>
            <template slot-scope="scope">{{ scope.row.sonmetal || scope.row.basemetal }}</template>
          </el-table-column>
          <el-table-column align="center" label="子材外径" width="120" prop="sonmetaldiameter" resizable>
            <template slot-scope="scope">{{ scope.row.sonmetaldiameter || scope.row.basemetaldiameter }}</template>
          </el-table-column>
          <el-table-column align="center" label="子材壁厚" width="120" prop="sonmetalthickness" resizable>
            <template slot-scope="scope">{{ scope.row.sonmetalthickness || scope.row.basemetalthickness }}</template>
          </el-table-column>
          <el-table-column align="center" label="焊接方法" width="200" prop="weldingmethod" resizable>
            <template slot-scope="scope">
              <el-select size="mini" style="width:98%" filterable collapse-tags clearable multiple
                v-model="scope.row.weldingmethod">
                <el-option v-for="(item, indekey) in hjffList" :key="item.id" :label="item.momWeldMethodName"
                  :value="item.id">
                </el-option>
              </el-select>
            </template>
          </el-table-column>
          <el-table-column align="center" label="探伤节点" width="120" prop="flawnode" resizable>
            <template slot-scope="scope">{{ scope.row.flawnode || '-' }}</template>
          </el-table-column>
          <el-table-column align="center" label="探伤方法" width="220" prop="flawtype" resizable>
            <template slot-scope="scope">
              <el-select size="mini" style="width:98%" filterable clearable multiple
                @change="(newVal) => flawtypehandleChange(scope.row, newVal)" v-model="scope.row.flawtype">
                <el-option v-for="(item, indekey) in tsfsList" :key="item.momTsMethod" :label="item.momTsMethod"
                  :value="item.momTsMethod">
                </el-option>
              </el-select>
            </template>
          </el-table-column>
          <el-table-column align="center" label="探伤表单" width="140" show-overflow-tooltip prop="qcformtemplatename"
            resizable>
            <template slot-scope="scope">{{ scope.row.qcformtemplatename || '-' }}</template>
          </el-table-column>
          <el-table-column align="center" label="检验标准" width="250" show-overflow-tooltip prop="qcstandardname"
            resizable>
            <template slot-scope="scope">
              <el-select filterable multiple style="width: 98%" clearable v-model="scope.row.qcstandardname" size="mini"
                placeholder="检验标准">
                <el-option v-for="opt in tsbzList" :key="opt.id" :label="opt.momLLevelCode" :value="opt.id"></el-option>
              </el-select>
            </template>
          </el-table-column>
          <el-table-column align="center" label="总焊缝数" width="120" prop="totalnum" resizable></el-table-column>
          <div style="width:100%;padding-top: 10px;display: flex;justify-content: flex-end">
            <el-pagination :total="isPagination.total"  :current-page="isPagination.pageNumber"
              :page-sizes="isPagination.pageSizeOptions" :page-size="isPagination.pageSize" :small="true"
              @size-change="(e) => handlePageSize(e)" @current-change="(e) => handlePageNumber(e)"
              layout="total, sizes, prev, pager, next" background></el-pagination>
          </div>
        </el-table>
      </div>
      <!-- 成排弯   -->
      <div v-if="activeName == 3" style="padding-bottom: 30px;">
        <VTable :isBorder="true" :columns="columns2" isType="selection" :height="tableHeight2" :table-data="detailData"
          @selection-change="handleSelectionChange" :isPagination="isPagination" @handlePageSize="handlePageSize"
            @handlePageNumber="handlePageNumber">
          <template slot-scope="{ row, index }" slot="delegateissue">
            <el-tag size="mini" v-if="row.delegateissue == 0" type="info" effect="dark">未下发</el-tag>
            <el-tag size="mini" v-else type="success" effect="dark">已下发</el-tag>
          </template>
          <template slot-scope="{ row, index }" slot="qualified">
            <el-tag size="mini" v-if="row.qualified == 0" type="success" effect="dark">合格</el-tag>
            <el-tag size="mini" v-if="row.qualified == 1" type="danger" effect="dark">不合格</el-tag>
            <el-tag size="mini" v-if="row.qualified == 2" type="info" effect="dark">未检查</el-tag>
          </template>
          <template slot-scope="{ row, index }" slot="flawnode">
            <el-select size="mini" style="width:98%" filterable clearable v-model="row.flawnode">
              <el-option v-for="(item, indekey) in tsjdList" :key="item.momTsNode" :label="item.momTsNode"
                :value="item.momTsNode">
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="flawtype">
            <el-select size="mini" style="width:98%" filterable multiple clearable
              @change="(newVal) => flawtypehandleChange(row, newVal)" v-model="row.flawtype">
              <el-option v-for="(item, indekey) in tsfsList" :key="item.momTsMethod" :label="item.momTsMethod"
                :value="item.momTsMethod">
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="samplingproportion">
            <el-input @input="(val) => filterNumber(val, row, 2, 'samplingproportion')" :data-row="row" maxlength="6"
              style="width: 98%" v-model="row.samplingproportion" clearable placeholder="比例" size="mini"></el-input>
          </template>
          <template slot-scope="{ row, index }" slot="flawnode02">
            <el-select size="mini" style="width:98%" filterable clearable v-model="row.flawnode02">
              <el-option v-for="(item, indekey) in tsjdList" :key="item.momTsNode" :label="item.momTsNode"
                :value="item.momTsNode">
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="flawtype02">
            <el-select size="mini" style="width:98%" filterable multiple clearable v-model="row.flawtype02">
              <el-option v-for="(item, indekey) in tsfsList" :key="item.momTsMethod" :label="item.momTsMethod"
                :value="item.momTsMethod">
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="samplingproportion02">
            <el-input @input="(val) => filterNumber(val, row, 2, 'samplingproportion02')" :data-row="row" maxlength="6"
              style="width: 98%" v-model="row.samplingproportion02" clearable placeholder="比例2" size="mini"></el-input>
          </template>
          <template slot-scope="{ row, index }" slot="qcstandardname">
            <el-select filterable multiple style="width: 98%" clearable v-model="row.qcstandardname" size="mini"
              placeholder="检验标准">
              <el-option v-for="opt in tsbzList" :key="opt.id" :label="opt.momLLevelCode" :value="opt.id"></el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="pipesnumber">
            <el-input @input="(val) => filterNumber(val, row, 2, 'pipesnumber')" :data-row="row" maxlength="6"
              style="width: 98%" v-model="row.pipesnumber" clearable placeholder="管子根数" size="mini"></el-input>
          </template>
        </VTable>
      </div>
      <!-- 火工弯 -->
      <div v-if="activeName == 4" style="padding-bottom: 30px;">
        <VTable :isBorder="true" :columns="columns2" isType="selection" :height="tableHeight2" :table-data="detailData"
          @selection-change="handleSelectionChange" :isPagination="isPagination" @handlePageSize="handlePageSize"
            @handlePageNumber="handlePageNumber">
          <template slot-scope="{ row, index }" slot="delegateissue">
            <el-tag size="mini" v-if="row.delegateissue == 0" type="info" effect="dark">未下发</el-tag>
            <el-tag size="mini" v-else type="success" effect="dark">已下发</el-tag>
          </template>
          <template slot-scope="{ row, index }" slot="qualified">
            <el-tag size="mini" v-if="row.qualified == 0" type="success" effect="dark">合格</el-tag>
            <el-tag size="mini" v-if="row.qualified == 1" type="danger" effect="dark">不合格</el-tag>
            <el-tag size="mini" v-if="row.qualified == 2" type="info" effect="dark">未检查</el-tag>
          </template>
          <template slot-scope="{ row, index }" slot="flawnode">
            <el-select size="mini" style="width:98%" filterable clearable v-model="row.flawnode">
              <el-option v-for="(item, indekey) in tsjdList" :key="item.momTsNode" :label="item.momTsNode"
                :value="item.momTsNode">
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="flawtype">
            <el-select size="mini" style="width:98%" filterable multiple clearable
              @change="(newVal) => flawtypehandleChange(row, newVal)" v-model="row.flawtype">
              <el-option v-for="(item, indekey) in tsfsList" :key="item.momTsMethod" :label="item.momTsMethod"
                :value="item.momTsMethod">
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="samplingproportion">
            <el-input @input="(val) => filterNumber(val, row, 2, 'samplingproportion')" :data-row="row" maxlength="6"
              style="width: 98%" v-model="row.samplingproportion" clearable placeholder="比例" size="mini"></el-input>
          </template>
          <template slot-scope="{ row, index }" slot="flawnode02">
            <el-select size="mini" style="width:98%" filterable clearable v-model="row.flawnode02">
              <el-option v-for="(item, indekey) in tsjdList" :key="item.momTsNode" :label="item.momTsNode"
                :value="item.momTsNode">
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="flawtype02">
            <el-select size="mini" style="width:98%" filterable multiple collapse-tags clearable
              v-model="row.flawtype02">
              <el-option v-for="(item, indekey) in tsfsList" :key="item.momTsMethod" :label="item.momTsMethod"
                :value="item.momTsMethod">
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="samplingproportion02">
            <el-input @input="(val) => filterNumber(val, row, 2, 'samplingproportion02')" :data-row="row" maxlength="6"
              style="width: 98%" v-model="row.samplingproportion02" clearable placeholder="比例2" size="mini"></el-input>
          </template>
          <template slot-scope="{ row, index }" slot="qcstandardname">
            <el-select filterable multiple style="width: 98%" clearable v-model="row.qcstandardname" size="mini"
              placeholder="检验标准">
              <el-option v-for="opt in tsbzList" :key="opt.id" :label="opt.momLLevelCode" :value="opt.id"></el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="pipesnumber">
            <el-input @input="(val) => filterNumber(val, row, 2, 'pipesnumber')" :data-row="row" maxlength="6"
              style="width: 98%" v-model="row.pipesnumber" clearable placeholder="管子根数" size="mini"></el-input>
          </template>
        </VTable>
      </div>
      <!-- 绕焊 -->
      <div v-if="activeName == 5" style="padding-bottom: 30px;">
        <VTable :isBorder="true" :columns="columns3" isType="selection" :height="tableHeight2" :table-data="detailData"
          @selection-change="handleSelectionChange" :isPagination="isPagination" @handlePageSize="handlePageSize"
            @handlePageNumber="handlePageNumber">
          <template slot-scope="{ row, index }" slot="delegateissue">
            <el-tag size="mini" v-if="row.delegateissue == 0" type="info" effect="dark">未下发</el-tag>
            <el-tag size="mini" v-else type="success" effect="dark">已下发</el-tag>
          </template>
          <template slot-scope="{ row, index }" slot="qualified">
            <el-tag size="mini" v-if="row.qualified == 0" type="success" effect="dark">合格</el-tag>
            <el-tag size="mini" v-if="row.qualified == 1" type="danger" effect="dark">不合格</el-tag>
            <el-tag size="mini" v-if="row.qualified == 2" type="info" effect="dark">未检查</el-tag>
          </template>
          <template slot-scope="{ row, index }" slot="flawnode">
            <el-select size="mini" style="width:98%" filterable clearable v-model="row.flawnode">
              <el-option v-for="(item, indekey) in tsjdList" :key="item.momTsNode" :label="item.momTsNode"
                :value="item.momTsNode">
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="flawtype">
            <el-select size="mini" style="width:98%" filterable multiple clearable
              @change="(newVal) => flawtypehandleChange(row, newVal)" v-model="row.flawtype">
              <el-option v-for="(item, indekey) in tsfsList" :key="item.momTsMethod" :label="item.momTsMethod"
                :value="item.momTsMethod">
              </el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="qcstandardname">
            <el-select filterable multiple style="width: 98%" clearable v-model="row.qcstandardname" size="mini"
              placeholder="检验标准">
              <el-option v-for="opt in tsbzList" :key="opt.id" :label="opt.momLLevelCode" :value="opt.id"></el-option>
            </el-select>
          </template>
          <template slot-scope="{ row, index }" slot="samplingproportion">
            <el-input @input="(val) => filterNumber(val, row, 2, 'samplingproportion')" :data-row="row" maxlength="6"
              style="width: 98%" v-model="row.samplingproportion" clearable placeholder="抽检比例" size="mini"></el-input>
          </template>
          <template slot-scope="{ row, index }" slot="pipesnumber">
            <el-input @input="(val) => filterNumber(val, row, 2, 'pipesnumber')" :data-row="row" maxlength="6"
              style="width: 98%" v-model="row.pipesnumber" clearable placeholder="管子根数" size="mini"></el-input>
          </template>
        </VTable>
      </div>
      <!-- 管子对接焊 -->
      <div v-if="activeName == 6" style="padding-bottom: 30px;">
        <el-table :data="detailData" :border="true" key="table6" :height="tableHeight2" ref="multipleTable6"
          :row-key="getRowKeys" :header-cell-style="tableHeaderColor" @selection-change="handleSelectionChange"
          header-row-class-name="table-title" stripe>
          <el-table-column width="45" fixed="left" align="center" type="selection" />
          <el-table-column align="center" fixed="left" type="index" width="50" label="序号"></el-table-column>
          <el-table-column align="center" label="下发状态" width="120" prop="delegateissue" resizable>
            <template slot-scope="scope">
              <el-tag size="mini" v-if="scope.row.delegateissue == 0 || scope.row.delegateissue == null" type="info"
                effect="dark">未下发</el-tag>
              <el-tag size="mini" v-else type="success" effect="dark">已下发</el-tag>
            </template>
          </el-table-column>
          <el-table-column align="center" prop="momweldcode" width="120" label="焊缝编号"></el-table-column>
          <el-table-column align="center" label="批次号" width="120" prop="momby2" resizable>
            <template slot-scope="scope">
              {{ scope.row.momby2 || '-' }}
          </template>
          </el-table-column>
          <el-table-column align="center" label="母材材质" width="120" prop="basemetal" resizable>
            <template slot-scope="scope">{{ scope.row.basemetal || '-' }}</template>
          </el-table-column>
          <el-table-column align="center" label="母材外径" width="120" prop="basemetaldiameter" resizable>
            <template slot-scope="scope">{{ scope.row.basemetaldiameter || '-' }}</template>
          </el-table-column>
          <el-table-column align="center" label="母材壁厚" width="120" prop="basemetalthickness" resizable>
            <template slot-scope="scope">{{ scope.row.basemetalthickness || '-' }}</template>
          </el-table-column>
          <el-table-column align="center" label="子材材质" width="120" prop="sonmetal" resizable>
            <template slot-scope="scope">{{ scope.row.sonmetal || scope.row.basemetal }}</template>
          </el-table-column>
          <el-table-column align="center" label="子材外径" width="120" prop="sonmetaldiameter" resizable>
            <template slot-scope="scope">{{ scope.row.sonmetaldiameter || scope.row.basemetaldiameter }}</template>
          </el-table-column>
          <el-table-column align="center" label="子材壁厚" width="120" prop="sonmetalthickness" resizable>
            <template slot-scope="scope">{{ scope.row.sonmetalthickness || scope.row.basemetalthickness }}</template>
          </el-table-column>
          <el-table-column align="center" label="焊接方法" width="200" prop="weldingmethod" resizable>
            <template slot-scope="scope">
              <el-select size="mini" style="width:98%" filterable collapse-tags clearable multiple
                v-model="scope.row.weldingmethod">
                <el-option v-for="(item, indekey) in hjffList" :key="item.id" :label="item.momWeldMethodName"
                  :value="item.id">
                </el-option>
              </el-select>
            </template>
          </el-table-column>
          <el-table-column align="center" label="探伤节点" width="120" prop="flawnode" resizable>
            <template slot-scope="scope">{{ scope.row.flawnode || '-' }}</template>
          </el-table-column>
          <el-table-column align="center" label="探伤方法" width="220" prop="flawtype" resizable>
            <template slot-scope="scope">
              <el-select size="mini" style="width:98%" filterable clearable multiple
                @change="(newVal) => flawtypehandleChange(scope.row, newVal)" v-model="scope.row.flawtype">
                <el-option v-for="(item, indekey) in tsfsList" :key="item.momTsMethod" :label="item.momTsMethod"
                  :value="item.momTsMethod">
                </el-option>
              </el-select>
            </template>
          </el-table-column>
          <el-table-column align="center" label="探伤表单" width="140" show-overflow-tooltip prop="qcformtemplatename"
            resizable>
            <template slot-scope="scope">{{ scope.row.qcformtemplatename || '-' }}</template>
          </el-table-column>
          <el-table-column align="center" label="检验标准" width="250" show-overflow-tooltip prop="qcstandardname"
            resizable>
            <template slot-scope="scope">
              <el-select filterable multiple style="width: 98%" clearable v-model="scope.row.qcstandardname" size="mini"
                placeholder="检验标准">
                <el-option v-for="opt in tsbzList" :key="opt.id" :label="opt.momLLevelCode" :value="opt.id"></el-option>
              </el-select>
            </template>
          </el-table-column>
          <!-- <el-table-column align="center" label="总焊缝数" width="120" prop="totalnum" resizable></el-table-column> -->
          
          <el-table-column align="center" prop="groove" width="120" label="坡口形式" >
            <template slot-scope="scope">{{ scope.row.groove || 'U' }}</template>
          </el-table-column>
          <el-table-column align="center" prop="momComponentDrawNo" width="120" label="检验结果">
            <template slot-scope="scope">
              <el-tag size="mini" v-if="scope.row.qualified == 0" type="success" effect="dark">合格</el-tag>
              <el-tag size="mini" v-else-if="scope.row.qualified == 1" type="danger" effect="dark">不合格</el-tag>
              <el-tag size="mini" v-else type="info" effect="dark">未检验</el-tag>
            </template>
          </el-table-column>
          <el-table-column align="center" prop="" width="120" label="返修次数"></el-table-column>
          <el-table-column align="center" prop="" width="120" label="缺陷类型"></el-table-column>
          <el-table-column align="center" prop="" width="120" label="缺陷尺寸"></el-table-column>
        </el-table>
         <div style="width:100%;padding-top: 10px;display: flex;justify-content: flex-end">
            <el-pagination :total="isPagination.total"  :current-page="isPagination.pageNumber"
              :page-sizes="isPagination.pageSizeOptions" :page-size="isPagination.pageSize" :small="true"
              @size-change="(e) => handlePageSize(e)" @current-change="(e) => handlePageNumber(e)"
              layout="total, sizes, prev, pager, next" background></el-pagination>
          </div>
      </div>

    </modals>
  </div>
</template>

<script>
import modals from "@/components/modal/modal.vue";
import VTable from "@/components/Table_Component/Table_Component.vue";
import util from "@/utils/utils.js";
export default {
  name: "DelegationPushDialog",
  components: {
    modals, VTable
  },
  data() {
    return {
       // 主列表分页参数
        isPagination: {
          pageNumber: 1,
          pageSize: 50,
          pageSizeOptions: [50,100,150],
          total: 0,
        },
      updateform: {
        flawtype: [],
        qcstandardname: [],
      },
      columns2: [
        {
          slot: "delegateissue",
          align: "center",
          width: "100",
          label: "是否下发",
        },
        {
          slot: "qualified",
          align: "center",
          label: "检验结果",
          width: "100",
        },
        {
          prop: "pdrawingnumber",
          align: "center",
          width: "120",
          label: "零件图号",
        },
        {
          prop: "momby2",
          align: "center",
          width: "120",
          label: "批次号",
        },
         {
          prop: "basemetal",
          align: "center",
          width: "120",
          label: "母材材质",
        }, {
          prop: "basemetaldiameter",
          align: "center",
          width: "120",
          label: "母材外径",
        }, {
          prop: "basemetalthickness",
          align: "center",
          width: "120",
          label: "母材壁厚",
        }, {
          prop: "sonmetal",
          align: "center",
          width: "120",
          label: "子材材质",
        }, {
          prop: "packageno",
          align: "center",
          width: "120",
          label: "弯曲角度",
        }, {
          slot: "flawnode",
          align: "center",
          width: "160",
          label: "探伤节点",
        }, {
          slot: "samplingproportion",
          align: "center", width: "140",
          label: "抽检比例",
        },
        // {
        //   slot: "flawnode02",
        //   align: "center",
        //   width: "160",
        //   label: "探伤节点2",
        // },
        // {
        //   slot: "flawtype02",
        //   align: "center",
        //   width: "180",
        //   label: "探伤方法2",
        // },
        // {
        //   prop: "samplingproportion02",
        //   align: "center",width: "140",
        //   label: "抽检比例2",
        // },
        {
          slot: "flawtype",
          align: "center",
          width: "220",
          label: "探伤方法",
        }, {
          slot: "qcstandardname",
          width: "230",
          align: "center",
          label: "检验标准",
        }, {
          slot: "pipesnumber",
          align: "center",
          width: "140",
          label: "管子根数",
        }
      ],
      columns3: [
        {
          slot: "delegateissue",
          align: "center",
          label: "是否下发",
        },
        {
          slot: "qualified",
          align: "center",
          label: "检验结果",
        },
        {
          prop: "pdrawingnumber",
          align: "center",
          label: "零件图号",
        },  {
          prop: "momby2",
          align: "center",
          width: "120",
          label: "批次号",
        },{
          prop: "basemetal",
          align: "center",
          label: "母材材质",
        }, {
          prop: "basemetaldiameter",
          align: "center",
          label: "母材外径",
        }, {
          prop: "basemetalthickness",
          align: "center",
          label: "母材壁厚",
        }, {
          prop: "sonmetal",
          align: "center",
          label: "子材材质",
        }, {
          slot: "flawnode",
          align: "center",
          width: "160",
          label: "探伤节点",
        }, {
          slot: "flawtype",
          align: "center",
          width: "220",
          label: "探伤方法",
        }, {
          slot: "qcstandardname",
          align: "center",
          width: "230",
          label: "检验标准",
        }, {
          slot: "pipesnumber",
          align: "center",
          width: "140",
          label: "管子根数",
        },],
      activeName: "6", //默认管子对接焊
      detailData: [], //弹窗列表数据
      detailSelectData: [], //弹窗选中的数据
      detailform: {
        pdrawingnumber: "", //部件图号
      },
      tsfsList: [], //探伤方式下拉数据
      tsjdList: [], //探伤节点下拉数据
      tsbzList: [], //检验标准下拉数据
      hjffList: [], //焊接方法下拉数据
      tableHeight2: "",
      tableHeight3: "",
      partOrderId: "", // 保存主表id
    };
  },
  mounted() {
    this.tableHeight2 = window.innerHeight - 270 + "px";
    this.tableHeight3 = window.innerHeight - 230 + "px";
    window.onresize = () => {
      this.tableHeight2 = window.innerHeight - 270 + "px";
      this.tableHeight3 = window.innerHeight - 230 + "px";
    };
  },
  methods: {
    // 探伤方法改变时，检验标准清空
    flawtypehandleChange(row, newSelectedArr) {
      // 同步把 model 更新为最新勾选数组（防止视图与数据不一致）
      row.flawtype = [...newSelectedArr]

      // 收集当前所有选中探伤方法对应的 momRemark
      const matchList = []
      const flawTypeArr = Array.isArray(newSelectedArr) ? newSelectedArr : []
      flawTypeArr.forEach(val => {
        const findItem = this.tsfsList.find(item => item.momTsMethod == val)
        if (findItem) matchList.push(findItem.momRemark)
      })

      // 重新筛选：只保留现在能匹配上的检验标准ID，自动删掉取消勾选对应的项
      const qcstandardname = this.tsbzList
        .filter(item => matchList.includes(item.momLLevelCode))
        .map(item => item.id)

      // 直接覆盖，取消单个也会同步剔除对应检验标准
      row.qcstandardname = qcstandardname
    },
    // 批量修改探伤方法和检验标准
    batchmodify() {
      if (this.detailSelectData.length == 0) {
        this.$message({
          message: "请选择要修改的数据",
          type: "error",
        });
        return;
      }
      if (this.updateform.flawtype.length == 0) {
        this.$message({
          message: "请选择探伤方法",
          type: "error",
        });
        return;
      }
      if (this.updateform.qcstandardname.length == 0) {
        this.$message({
          message: "请选择检验标准",
          type: "error",
        });
        return;
      }
      this.$confirm("确定要批量修改选中数据吗?", "温馨提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      }).then(() => {
        this.$message({ type: "success", message: "批量修改成功!" });
        this.detailSelectData.forEach(item => {
          item.flawtype = this.updateform.flawtype
          item.qcstandardname = this.updateform.qcstandardname
        });
        this.updateform = util.resetForm(this.updateform)
      }).catch(() => { });

    },
    // 获取探伤节点下拉数据
    get_tsjdListdata() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomfgmtsnodez_frm/extension/filter", this.$axiosdata()).then((res) => {
        if (res.status == 200) {
          this.tsjdList = res.data.returnValue.result
        }
      });
    },
    // 获取探伤方式下拉数据
    get_tsfsListdata() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomfgmtsmethodz_frm/extension/filter", this.$axiosdata()).then((res) => {
        if (res.status == 200) {
          this.tsfsList = res.data.returnValue.result
        }
      });
    },
    // 获取焊接方法下拉数据
    get_hjffListdata() {
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomfgmweldmethodz_frm/extension/filter", this.$axiosdata()).then((res) => {
        this.hjffList = res.data.returnValue ? res.data.returnValue.result : []
      });
    },
    // 获取标准工序维护数据
    get_tsbzListdata(value) {
      let datas = {
        datalist: [
          {
            Relation: 2,
            name: "momProcessCode",
            value: value || "",
            Compare: 6,
          },
          {
            Relation: 1,
            name: "momProcessName",
            value: value || "",
            Compare: 6,
          },
        ],
        IsUsePagination: true,
        pageNumber: 1,
        pageSize: 500,
      };
      if (!value) {
        datas.datalist = [];
      }
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/dgmomglyjyzzjyfromz_frm/extension/filter",
        this.$axiosdata(datas)).then((res) => {
          if (res.status == 200) {
            this.tsbzList = res.data.returnValue.result;
          } else {
            this.tsbzList = [];
          }
        });
    },
    // 输入框处理
    filterNumber(val, row, type, prpo) {
      // 1. 格式化
      let newVal = val + '';
      if (type === 2) {
        newVal = newVal.replace(/[^\d]/g, '');
      } else {
        newVal = newVal.replace(/[^\d.]/g, '');
        if (newVal === '.') newVal = '0.';
        let arr = newVal.split('.');
        if (arr.length > 2) newVal = arr[0] + '.' + arr[1];
        if (arr[1]?.length > 2) newVal = arr[0] + '.' + arr[1].substring(0, 2);
      }
      // 2. 直接赋值
      row[prpo] = newVal;
      //强制整个表格重新渲染
      // this.tableData2 = JSON.parse(JSON.stringify(this.tableData2));
    },
    // 初始化弹窗
    init(partOrderId) {
      this.isPagination.pageNumber = 1;
      this.partOrderId = partOrderId;
      this.detailData = [];
      this.detailSelectData = [];
      this.detailform.pdrawingnumber = "";
      this.activeName = "6";
      this.$refs.modal.handchange(true);
      this.get_tsjdListdata(); //获取探伤节点下拉数据
      this.get_tsfsListdata(); //获取探伤方式下拉数据
      this.get_tsbzListdata(""); //获取检验标准下拉数据
      this.get_hjffListdata(); //获取焊接方法下拉数据
      setTimeout(() => {
        if (this.activeName == 1 || this.activeName == 2) {
          this.getqueryWeldTreeByPartId();
        }else {
          this.get_queryWeldListByWeldTypeName();
        }

      }, 100);
    },
    // 筛选
    submit_change() {
      this.isPagination.pageNumber = 1;
      if (this.activeName == 1 || this.activeName == 2) {
        this.getqueryWeldTreeByPartId();
      }else {
        this.get_queryWeldListByWeldTypeName();
      }
    },
    // 获取弹窗列表
    getqueryWeldTreeByPartId() {
      let loadingInstance = this.$Loading.service();
      let url = ''
      if (this.activeName == 1) {
        url = "/api/dgmompt/dgmomgl/v1.0/mom/WeldingTaskWT/queryWeldTreeByPartId"
      } else {
        url = "/api/dgmompt/dgmomgl/v1.0/mom/WeldingTaskWT/queryAttachmentFlawDetectWeldTreeByPartId/"+this.isPagination.pageSize+"/"+this.isPagination.pageNumber
      }
      this.$http
        .post(url, {
          partorderid: this.partOrderId,
          pdrawingnumber: this.detailform.pdrawingnumber,
        })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              let matchList = []
              res.data.data.forEach((item) => {
                if (this.activeName == 1) {
                  item.weldingmethod = item.weldingmethod ? item.weldingmethod.split(',') : ['ea424d80-bc6b-4aa4-8a13-35ff57cc13bd', 'f630d010-1f2a-4392-b59e-d6c1e87df767']
                } else if (this.activeName == 2) {
                  item.weldingmethod = item.weldingmethod ? item.weldingmethod.split(',') : ['2f123cf4-e47c-450d-af37-82e2818d1431']
                } else {
                  item.weldingmethod = item.weldingmethod ? item.weldingmethod.split(',') : []
                }
                item.flawtype = item.flawtype ? item.flawtype.split(',') : []
                // item.flawnode =item.flawnode?item.flawnode.split(','):[]
                item.qcstandardname = item.qcstandardname ? item.qcstandardname.split(',') : []
                item.id = util.generateuuid();
                item.totalnum = item.children ? item.children.length : 0;
                item.pdrawingnumber = item.pdrawingnumber || "";
                item.flawtype.forEach(val => {
                  const findItem = this.tsfsList.find(item => item.momTsMethod == val)
                  if (findItem) matchList.push(findItem.momRemark)
                })
                this.tsbzList.forEach(items => {
                  if (matchList.includes(items.momLLevelCode)) {
                    item.qcstandardname.push(items.id)
                  }
                })
              });
              this.detailData = res.data.data || [];
              this.isPagination.total = res.data.totality || 0;
            } else {
              this.detailData = [];
              this.isPagination.total =  0;
              this.$message.error(res.data.msg || "查询失败" + res.data.code);
            }
          }
        });
    },
    // 获取成排弯，火工弯，烧焊数据
    get_queryWeldListByWeldTypeName() {
      let loadingInstance = this.$Loading.service();
      let weldtypename = "";
      switch (this.activeName) {
        case "3":
          weldtypename = "成排弯曲面探伤";
          break;
        case "4":
          weldtypename = "火工弯探伤";
          break;
        case "6":
          weldtypename = "管子对接焊缝";
          break;
        default:
          weldtypename = "绕焊区域探伤";
      }
      this.$http.post('/api/dgmompt/dgmomgl/v1.0/mom/WeldingTaskWT/queryWeldListByWeldTypeName/'+this.isPagination.pageSize+'/'+this.isPagination.pageNumber, {
        partorderid: this.partOrderId,
        weldtypename: weldtypename,
        pdrawingnumber: this.detailform.pdrawingnumber,
      })
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          //  console.log('成排弯，火工弯，烧焊',res);
          if (res.status == 200) {
            if (res.data.code == 200) {
              res.data.data.forEach((item) => {
                item.flawtype = item.flawtype ? item.flawtype.split(',') : []
                item.qcstandardname = item.qcstandardname ? item.qcstandardname.split(',') : []
                item.samplingproportion02 = item.packageno >= 90 ? 5 : 0
                // item.flawnode = this.activeName==4?'弯制后':'热处理前'
              });
              this.isPagination.total = res.data.totality || 0;
              this.detailData = res.data.data || [];
            } else {
              this.detailData = [];
              this.isPagination.total =  0;
              this.$message.error(res.data.msg || "查询失败" + res.data.code);
            }
          }
        });
    },
    // 下发接口
    pushRayEntrustmentFixedWeld() {
      let loadingInstance = this.$Loading.service();
      this.$http
        .post(
          "/api/dgmompt/dgmomgl/v1.0/mom/WeldingTaskWT/pushRayEntrustmentFixedWeld",
          {
            weldqctaskids: this.detailSelectData
              .map((item) => item.children || [])
              .flat()
              .map((child) => child.weldqctaskid)
              .filter((id) => id != null)
              .join(","),
          }
        )
        .then((res) => {
          this.$nextTick(() => {
            loadingInstance.close();
          });
          if (res.status == 200) {
            if (res.data.code == 200) {
              this.$message.success(res.data.msg || "下发成功" + res.data.code);
              setTimeout(() => {
                this.getqueryWeldTreeByPartId();
              }, 300);
            } else {
              this.detailData = [];
              this.$message.error(res.data.msg || "下发失败" + res.data.code);
            }
          }
        });
    },
    // 下发按钮
    issuechange() {
      let arrlist = json.parse(JSON.stringify(this.detailSelectData))
      for (let i = 0; i < arrlist.length; i++) {
        const item = arrlist[i];
        if (item.delegateissue == "1") {
          this.$message.error("选中数据中包含了已下发的数据，请重新选择！");
          return;
        }
        item.weldingmethod = item.weldingmethod.join(',')
        item.flawtype = item.flawtype.join(',')
        item.qcstandardname = item.qcstandardname.join(',')
      }
      this.$confirm("确认要将选中的数据进行下发吗？", "提示", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      }).then(() => {
        this.pushRayEntrustmentFixedWeld();
      }).catch(() => { });
    },
    // 表头样式
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (rowIndex === 0) {
        return "color:rgba(0, 0, 0, .65);height:40px;font-weight: 600;background-color:#F0F0F1;font-size:14px";
      }
    },
    // 行唯一标识
    getRowKeys(row) {
      return row.id || row.weldqctaskid || Math.random().toString(36).substr(2, 9);
    },
    // 点击暂开收起
    handleExpandChange(row, expandedRows) { },
    // tab切换
    handleClick(tab, event) {
      this.isPagination.pageNumber = 1;
      const newActive = tab.name
      this.detailData = []
      this.detailSelectData = []
      this.$nextTick(() => {
        if (newActive == '1' || newActive == '2') {
          this.getqueryWeldTreeByPartId();
        } else {
          this.get_queryWeldListByWeldTypeName();
        }
      })
    },
    //主列表 一页显示条数
      handlePageSize(e) {
        this.isPagination.pageSize = e;
        this.isPagination.pageNumber = 1;
       if(this.activeName==1||this.activeName==2){
          this.getqueryWeldTreeByPartId();
        }else{
          this.get_queryWeldListByWeldTypeName();
        }
      },
      // 主列表 页码
      handlePageNumber(e) {
        this.isPagination.pageNumber = e;
        if(this.activeName==1||this.activeName==2){
          this.getqueryWeldTreeByPartId();
        }else{
          this.get_queryWeldListByWeldTypeName();
        }
      },
    // 弹窗获取选中的ids
    handleSelectionChange(e) {
      this.detailSelectData = e;
    },
    // 取消
    cancellation() {
      this.$refs.modal.handchange(false);
    },
    // 保存
    saveclick() {
      // 根据实际需求实现保存逻辑
    },
  },
};
</script>

<style scoped>
/* 隐藏非activeName=1时的展开箭头 */
:deep(.hide-expand-arrow .el-table__expand-icon) {
  display: none !important;
}

/* 收缩单元格内边距，消除留白挤压 */
:deep(.hide-expand-arrow) {
  padding: 0 !important;
}

::v-deep .el-dialog--center .el-dialog__body {
  text-align: initial;
  padding: 5px 15px;
}
</style>
