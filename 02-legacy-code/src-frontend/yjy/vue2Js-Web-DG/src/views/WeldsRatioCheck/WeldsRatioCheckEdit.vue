<template>
    <div>
        <el-dialog title="部件焊缝类型关联" :visible.sync="dialogVisible" :close-on-click-modal="false" top="4vh" width="68%" :before-close="handleClose"
            center>
            <div v-loading="loadingall">
                <!-- 穿梭框 -->
                <div style="  display: flex;   justify-content: center;height: 68vh ">
                    <div>
                        <el-form size="mini" :inline="true">
                            <!-- 输入框 -->
                            <el-form-item label="部件类型">
                                <!-- clearable -->
                                <el-select @change="parttypeChange" filterable v-model="parttypeid" placeholder="部件类型">
                                    <el-option v-for="item in partTypeList" :key="item.id" :label="item.type"
                                        :value="item.id">
                                    </el-option>
                                </el-select>
                            </el-form-item>
                            <el-form-item label="制造标准">
                                <!-- clearable -->
                                <el-select v-model="facStandardId" filterable multiple style="width:400px" @change="parttypeChange" placeholder="制造标准">
                                    <el-option v-for="item in momLLevelCodeList" :key="item.id" :label="item.momLLevelCode" :value="item.id">
                                    </el-option>
                                </el-select>
                            </el-form-item>
                        </el-form>
                        <el-transfer v-loading="loading" :filter-method="filterMethod" filter-placeholder="焊缝类型名称"
                            :button-texts="['到左边', '到右边']" :titles="['未匹配', '已匹配',]" v-model="value"
                            @change="transferChange" :data="data">
                        </el-transfer>
                    </div>
                </div>
                <!-- 弹框底部按钮 -->
            </div>
            <span slot="footer" class="dialog-footer">
                <el-button :loading="loadingall" class="btn  bgcolor" @click="save_click">保存</el-button>
                <el-button class="btn" @click="handleClose">取 消</el-button>
            </span>
        </el-dialog>
    </div>
</template>

<script>
export default {
    data() {
        return {
            loading: false,
            loadingall: false,
            partTypeList: [],
            data: [],//获取数据
            value: [],//回显
            dialogVisible: false,//弹框显示
            filterMethod(query, item) {
                // console.log(item.label,;
                if (item.label) {
                    return item.label.indexOf(query) > -1;//查询对应的拼音对比的是位置号
                } else {
                    return ''
                }

            },
            facStandardId:[],  //制造标准id
            parttypeid: '',// 部件类型绑定id
            parttypeType: '',// 部件类型
            dellistid: [],
            momLLevelCodeList:[],   //制造标准下拉数据
        };
    },
    methods: {
        transferChange(value, direction, movedKeys) {
            if (direction == 'left') {
                // movedKeys.map(item => {
                //    this.dellistid.map(itemdel => {
                //     if()
                // }) 
                // })
                this.dellistid.push(...movedKeys)
                let lll = Array.from(new Set(this.dellistid))
            }
        },
        //保存事件
        async save_click() {
            let adddata = []
            let deldata = []
            if (this.value.length == 0) {
                return this.$message({
                    message: '无匹配数据',
                    type: 'warning'
                });
            }
            this.data.map((item, index) => {
                //查找data里面每之前没匹配的数据状态为1
                this.value.map(itemselect => {
                    if (itemselect == item.key && item.model == 1) {
                        adddata.push(item.key)
                        // } else if (item.key !== itemselect ) {
                        // console.log(item,itemselect);
                        //     //判断itemselect数据id的没有,但是model为2的，2的数据是已经绑定过的数据，但是却不在选择数据里面，说明是被删除的数据
                        //     if (item.model == 2) {
                        //        console.log(item, itemselect); 
                        //     }
                        //     deldata.push(item)
                    }
                })
                this.dellistid.map(delitem => {
                    if (delitem == item.key && item.model == 2) {
                        deldata.push(item.key)
                    }
                })
            })
          
            this.loadingall = true
            let MOMWELDTYPENAMELIST = []
            this.data.map(item => {
                this.value.forEach(itemselect => {
                    if (itemselect == item.key) {
                        MOMWELDTYPENAMELIST.push(item.label)
                    }
                })
            })
            let datas= {
                addmomweldtype: adddata,
                delectmomweldtype: deldata,
                momparttype: this.parttypeType,
                momweldtype: this.value,
                momweldtypenamelist: MOMWELDTYPENAMELIST,
                parttypeid: this.parttypeid,
                facstandardid:this.facStandardId.join(','),
                rn: 0
            }
            // console.log(datas);
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/WeldSamplingProportion/addWeldSamplingProportion', datas)
            if (res.code == 200) {
                this.$message({
                    message: res.msg,
                    type: 'success'
                });
                
                this.handleClose()
                this.$emit('search_click')
                this.loadingall = false
            } else {
                this.$message({
                    message: res.msg,
                    type: 'warning'
                });
                this.loadingall = false
            }

        },
        //编辑弹窗回显
        initedit(row) {
            // this.parttypeid=row.parttypeid
            this.init()
        },
        //打开弹窗初始方法
        async init(momLLevelCodeList) {
            if(momLLevelCodeList){
                this.momLLevelCodeList=momLLevelCodeList 
            }
            this.dialogVisible = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/WeldSamplingProportion/queryPartType',)
            this.partTypeList = res.data.partType
        },
        parttypeChange() {
            this.partTypeList.map(item => {
                if (item.id == this.parttypeid) {
                    this.parttypeType = item.type
                }
            })
            if(this.facStandardId.length>0&&this.parttypeType){
                this.queryAllWeldType()
            }else{
                this.data=[]
            }
           
        },
        async queryAllWeldType() {
            this.loading = true
            let res = await this.$post('/api/dgmompt/dgmomgl/v1.0/WeldSamplingProportion/queryAllWeldType/' + this.parttypeid+'/'+this.facStandardId.join(','),
                // { partId: this.parttype }
            )
            this.value = []
            this.data = []
            if (res.data.noMatchingWeldTypeList&&res.data.noMatchingWeldTypeList.length !== 0) {
                res.data.noMatchingWeldTypeList.forEach((item, index) => {
                    this.data.push({ //获取未匹配数据
                        label: item.momweldtypename,
                        key: item.id,
                        model: 1,//未匹配的数据
                    });
                });
            }
            if (res.data.matchingWeldTypeList&&res.data.matchingWeldTypeList.length !== 0) {
                res.data.matchingWeldTypeList.forEach((item, index) => {
                    this.value.push(item.id)//这里是未匹配的数据回显
                    // this.value = []//这里是未匹配的数据回显
                    this.data.push({//结合已匹配数据
                        label: item.momweldtypename,
                        key: item.id,
                        model: 2,//已经匹配的数据
                    });
                });
            }
            this.loading = false
        },
        //取消按钮关闭弹框
        handleClose() {
            this.facStandardId=[]
            this.dialogVisible = false
            this.data = []
            this.value = []
            this.dellistid = []
            this.parttypeid = ''
            this.parttypeType = ''
        },
    },
};
</script>
<style></style>