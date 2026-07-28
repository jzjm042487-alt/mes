<template>
  <div>
    <div class="f-page-main">
      <div class="table-header fx-b-c" style="padding: 12px 12px 0 14px">
        <div class="fx" style="align-items: baseline">
          <span class="f-title-icon f-text-orna-manage">
            <i class="f-icon f-icon-page-title-administer"></i>
          </span>
          <h4>质量检验部宣传栏配置</h4>
        </div>
        <div class="fx fx-group">
          <el-button size="small" @click="save_change">保存</el-button>
        </div>
      </div>

      <!-- 第一行模块：党委、主题活动、工作计划、公开栏 -->
      <div class="flexw" style="width: 96%;padding-top: 30px;height: 46vh;">
        <!-- 党委工作主题（纯文本，无上传） -->
        <div class="modalupdate" style="width: 24%;">
         <div style="display: flex; align-items: center; gap: 8px; margin-bottom: 10px;">
             <el-input 
            v-model="form1.momTitle" 
            maxlength="15" 
            placeholder="党委工作主题" 
            size="mini" 
            clearable 
            style="margin-bottom: 10px;" 
            @blur="checkEmpty(form1)"
          />
             <el-button size="mini" type="primary" icon="el-icon-plus" @click="addItem(form1)" :disabled="form1.list.length >= 5" circle></el-button>
         </div>

          <div v-for="(item, index) in form1.list" :key="index" style="margin-bottom: 8px;display: flex; align-items: center; gap: 8px;">
            <span style="display: inline-block; width: 50px;">第{{ index + 1 }}行：</span>
            <el-input 
              v-model="item.momChildTitle" 
              maxlength="7" 
              placeholder="请输入" 
              size="mini" 
              style="width: 80%;" 
              clearable 
              @blur="checkItemEmpty(item)"
            />
            <el-tooltip content="删除" placement="top">
              <el-button size="mini" :disabled="form1.list.length <= 1" type="danger" icon="el-icon-delete" @click="removeItem(form1, index)" circle></el-button>
            </el-tooltip>
          </div>
        </div>

        <!-- 主题活动（默认1条，支持新增，最多8条） -->
        <div class="modalupdate" style="width: 24%;">
          <div style="display: flex; align-items: center; gap: 8px; margin-bottom: 10px;">
            <el-input v-model="form2.momTitle" maxlength="10" placeholder="主题活动" size="mini" clearable style="flex: 1;" />
            <el-button size="mini" type="primary" icon="el-icon-plus" @click="addItem(form2)" :disabled="form2.list.length >= 8" circle></el-button>
          </div>
          <div v-for="(item, index) in form2.list" :key="index" style="margin-bottom: 8px; display: flex; align-items: center; gap: 8px;">
            <span style="display: inline-block; width: 50px;">第{{ index + 1 }}行：</span>
            <el-input v-model="item.momChildTitle" maxlength="20" placeholder="标题" size="mini" style="flex: 1;" clearable />
            <el-upload 
              action="/" 
              :show-file-list="false" 
              :http-request="(file) => uploadFile(file, form2, index)"
              :auto-upload="true"
            >
              <el-button size="mini" type="primary" icon="el-icon-upload" circle></el-button>
            </el-upload>
            <el-tooltip content="预览" placement="top">
              <el-button size="mini" type="primary" icon="el-icon-view" v-if="item.momPictureId.attachmentId" @click="previewFile(item.momPictureId)" circle></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button size="mini" :disabled="form2.list.length <= 1" style="margin-left: 0;" type="danger" icon="el-icon-delete" @click="removeItem(form2, index)" circle></el-button>
            </el-tooltip>
          </div>
        </div>

        <!-- 工作计划（默认1条，支持新增，最多8条） -->
        <div class="modalupdate" style="width: 24%;">
          <div style="display: flex; align-items: center; gap: 8px; margin-bottom: 10px;">
            <el-input v-model="form3.momTitle" maxlength="10" placeholder="工作计划" size="mini" clearable style="flex: 1;" />
            <el-button size="mini" type="primary" icon="el-icon-plus" @click="addItem(form3)" :disabled="form3.list.length >= 8" circle></el-button>
          </div>
          <div v-for="(item, index) in form3.list" :key="index" style="margin-bottom: 8px; display: flex; align-items: center; gap: 8px;">
            <span style="display: inline-block; width: 50px;">第{{ index + 1 }}行：</span>
            <el-input v-model="item.momChildTitle" maxlength="20" placeholder="标题" size="mini" style="flex: 1;" clearable />
            <el-upload 
              action="/" 
              :show-file-list="false" 
              :http-request="(file) => uploadFile(file, form3, index)"
              :auto-upload="true"
            >
              <el-button size="mini" type="primary" icon="el-icon-upload" circle></el-button>
            </el-upload>
            <el-tooltip content="预览" placement="top">
              <el-button size="mini" type="primary" icon="el-icon-view" v-if="item.momPictureId.attachmentId" @click="previewFile(item.momPictureId)" circle></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button size="mini" :disabled="form3.list.length <= 1" style="margin-left: 0;"  type="danger" icon="el-icon-delete" @click="removeItem(form3, index)" circle></el-button>
            </el-tooltip>
          </div>
        </div>

        <!-- 公开栏（默认1条，支持新增，最多8条） -->
        <div class="modalupdate" style="width: 24%;">
          <div style="display: flex; align-items: center; gap: 8px; margin-bottom: 10px;">
            <el-input v-model="form4.momTitle" maxlength="10" placeholder="公开栏" size="mini" clearable style="flex: 1;" />
            <el-button size="mini" type="primary" icon="el-icon-plus" @click="addItem(form4)" :disabled="form4.list.length >= 8" circle></el-button>
          </div>
          <div v-for="(item, index) in form4.list" :key="index" style="margin-bottom: 8px; display: flex; align-items: center; gap: 8px;">
            <span style="display: inline-block; width: 50px;">第{{ index + 1 }}行：</span>
            <el-input v-model="item.momChildTitle" maxlength="20" placeholder="标题" size="mini" style="flex: 1;" clearable />
            <el-upload 
              action="/" 
              :show-file-list="false" 
              :http-request="(file) => uploadFile(file, form4, index)"
              :auto-upload="true"
            >
              <el-button size="mini" type="primary" icon="el-icon-upload" circle></el-button>
            </el-upload>
            <el-tooltip content="预览" placement="top">
              <el-button size="mini" type="primary" icon="el-icon-view" v-if="item.momPictureId.attachmentId" @click="previewFile(item.momPictureId)" circle></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button :disabled="form4.list.length <= 1" size="mini" style="margin-left: 0;"  type="danger" icon="el-icon-delete" @click="removeItem(form4, index)" circle></el-button>
            </el-tooltip>
          </div>
        </div>
      </div>

      <!-- 第二行模块：公司经营方针、廉政动态、员工风采、公司名称 -->
      <div class="flexw" style="width: 96%;padding-top: 30px;height: 46vh">
        <!-- 公司经营方针（纯文本，无上传） -->
        <div class="modalupdate" style="width: 24%;">
          <div style="display: flex; align-items: center; gap: 8px; margin-bottom: 10px;">
            <el-input 
              v-model="form5.momTitle"  
              maxlength="15" 
              placeholder="公司经营方针" 
              size="mini" 
              clearable 
              style="margin-bottom: 10px;" 
              @blur="checkEmpty(form5)"
            />
            <el-button size="mini" type="primary" icon="el-icon-plus" @click="addItem(form5)" :disabled="form5.list.length >= 5" circle></el-button>
          </div>
          <div v-for="(item, index) in form5.list" :key="index" style="margin-bottom: 8px;display: flex; align-items: center; gap: 8px;">
            <span style="display: inline-block; width: 50px;">第{{ index + 1 }}行：</span>
            <el-input 
              v-model="item.momChildTitle" 
              maxlength="7" 
              placeholder="请输入" 
              size="mini" 
              style="width: 80%;" 
              clearable 
              @blur="checkItemEmpty(item)"
            />
            <el-tooltip content="删除" placement="top">
              <el-button :disabled="form5.list.length <= 1" size="mini" style="margin-left: 0;" type="danger" icon="el-icon-delete" @click="removeItem(form5, index)" circle></el-button>
            </el-tooltip>
          </div>
        </div>

        <!-- 廉政动态（默认1条，支持新增，最多8条） -->
        <div class="modalupdate" style="width: 24%;">
          <div style="display: flex; align-items: center; gap: 8px; margin-bottom: 10px;">
            <el-input v-model="form6.momTitle" maxlength="10" placeholder="廉政动态" size="mini" clearable style="flex: 1;" />
            <el-button size="mini" type="primary" icon="el-icon-plus" @click="addItem(form6)" :disabled="form6.list.length >= 8" circle></el-button>
          </div>
          <div v-for="(item, index) in form6.list" :key="index" style="margin-bottom: 8px; display: flex; align-items: center; gap: 8px;">
            <span style="display: inline-block; width: 50px;">第{{ index + 1 }}行：</span>
            <el-input v-model="item.momChildTitle" maxlength="20"  placeholder="标题" size="mini" style="flex: 1;" clearable />
            <el-upload 
              action="/" 
              :show-file-list="false" 
              :http-request="(file) => uploadFile(file, form6, index)"
              :auto-upload="true"
            >
              <el-button size="mini" type="primary" icon="el-icon-upload" circle></el-button>
            </el-upload>
            <el-tooltip content="预览" placement="top">
              <el-button size="mini" type="primary" icon="el-icon-view" v-if="item.momPictureId.attachmentId" @click="previewFile(item.momPictureId)" circle></el-button>
            </el-tooltip>
            <el-tooltip content="删除" placement="top">
              <el-button :disabled="form6.list.length <= 1" size="mini" style="margin-left: 0;"  type="danger" icon="el-icon-delete" @click="removeItem(form6, index)" circle></el-button>
            </el-tooltip>
          </div>
        </div>

        <!-- 员工风采（图片上传，多张） -->
        <div class="modalupdate" style="width: 24%;">
          <el-input v-model="form7.momTitle" maxlength="10" placeholder="员工风采" size="mini" clearable style="margin-bottom: 10px;" />
          <el-upload
            action="/"
            ref="uploadStaff"
            list-type="picture-card"
            :show-file-list="true"
            :http-request="(file) => uploadImg(file, form7)"
            :file-list="form7.list"
            :on-preview="handlePreview"
            :on-remove="handleRemoveStaff"
            :limit="15"
            multiple
            :auto-upload="true" :preview-src-list="form7.list.map(item => item.url)"
            style="display: flex;  gap: 10px;"
            :class="form7.list.length >= 15 ? 'hide-upload-box' : ''"
          >
            <i class="el-icon-plus"></i>
          </el-upload>
        </div>

          

        <!-- 公司名称（图片上传，单张） -->
        <div class="modalupdate" style="width: 24%;">
          <el-input v-model="form8.momTitle" maxlength="18" placeholder="公司名称" size="mini" clearable style="margin-bottom: 10px;" />
          <el-upload
            action="/"
            ref="uploadCompany"
            list-type="picture-card"
            :show-file-list="true"
            :http-request="(file) => uploadImgSingle(file, form8)"
            :file-list="form8.list"
            :on-preview="handlePreview"
            :on-remove="handleRemoveCompany"
            :limit="1"
            :class="form8.list.length > 0 ? 'hide-upload-box' : ''"
            :auto-upload="true" :preview-src-list="form8.list.map(item => item.url)"
          >
            <i class="el-icon-plus"></i>
          </el-upload>
        </div>
      </div>
    </div>

    <!-- 预览弹窗 -->
    <el-dialog :visible.sync="dialogVisible" top="4vh" width="70%">
      <div v-if="previewType === 'img'" style="width: 100%;margin: auto;">
          <img class="ImagePreview" :src="previewUrl" alt="" v-if="previewType === 'img'" />
      </div>
      <iframe :src="previewUrl" width="100%" height="700px" frameborder="0" v-else></iframe>
    </el-dialog>
  </div>
</template>

<script>
import axios from "axios";
export default {
  name: "HomeView",
  data() {
    return {
      dialogVisible: false,
      previewUrl: "",
      previewType: "",
      URL:'',
      // 所有模块独立结构
      form1: { id: "", momModelSort:'1', momTitle: "", list: this.createItemList(1),momDataState: false },
      form2: { id: "", momModelSort:'2', momTitle: "", list: [this.createItem()] ,momDataState: false},
      form3: { id: "", momModelSort:'3', momTitle: "", list: [this.createItem()] ,momDataState: false},
      form4: { id: "", momModelSort:'4', momTitle: "", list: this.createItemList(1),momDataState: false },
      form5: { id: "", momModelSort:'5', momTitle: "", list: [this.createItem()],momDataState: false },
      form6: { id: "", momModelSort:'6', momTitle: "", list: [this.createItem()],momDataState: false },
      form7: { id: "", momModelSort:'7', momTitle: "", list: [],momDataState: false },
      form8: { id: "", momModelSort:'8', momTitle: "", list: [],momDataState: false },
    };
  },
  created(){
    this.URL=`http://${location.host}/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/`
    this.getdataList()
  },
  methods: {
    
     // 获取主列表数据
    getdataList(){
      let data = {
        datalist: [],
        IsUsePagination: false,
      };
      let loadingInstance = this.$Loading.service();
      this.$http.post("/api/dgmompt/dgmomgl/v1.0/zlxcllist_frm/extension/filter", data).then((res) => {
        loadingInstance.close();
        if (res.status == 200) {
         res.data.returnValue.result.forEach(item => {
          const num = item.momModelSort;
          if (num >= 1 && num <= 8) {
            this[`form${num}`].id = item.id;
            this[`form${num}`].momTitle = item.momTitle;
            this.getdetail(item.id,item.momModelSort)
          }
        });
        }else {
            this.$message.error(res.data.info || '查询失败');
          }
      }).catch(()=>{
        loadingInstance.close();
      })
    },
    // 查询详情数据
    getdetail(id,momModelSort){
      this.$http.put("/api/dgmompt/dgmomgl/v1.0/zlxcllist_frm/extension/retrieve/"+id,{
      "dataChange": [],
      "variableChange": null
      }).then((res) => {
          if (res.status == 200) {
            let item=res.data.returnValue
            const num = item.momModelSort;
             if (num >= 1 && num <= 8) {
              if(item.momModelSort==7||item.momModelSort==8){
                item.dgmomglsymzljybxclmxs.forEach((items)=>{
                  items.name=items.fileName
                  items.url=this.URL+`${items.momPictureId.attachmentId}`
                })
              }
              this[`form${num}`].list = item.dgmomglsymzljybxclmxs;
            }
          }
      })
    },
    // 保存数据
    save_change(){
      let data=[this.form1,this.form2,this.form3,this.form4,this.form5,this.form6,this.form7,this.form8]
      let loadingInstance = this.$Loading.service();
      return new Promise((resolve, reject) => {
        this.$http.post("/api/dgmompt/dgmomgl/v1.0/commonInterface/commonInterfaceService/saveZLXCL", data).then((res) => {
          loadingInstance.close();
          if (res.status == 200 && res.data.code == 200) {
            this.$message.success('保存成功！');
            setTimeout(() => {
              this.getdataList()
            }, 500);
            resolve(true)
          } else {
            this.$message.error(res.data.info || '保存失败');
            reject(false)
          }
        }).catch(()=>{
          loadingInstance.close();
          this.$message.error('保存失败');
          reject(false)
        })
      })
    },
    // 创建单个行数据（统一格式）
    createItem() {
      return {
        id: "",
        momChildTitle: "",
        momLinkInformation: "",
        momPictureId: { 
          attachmentId: "", 
          fileName: "", 
          fileSize: 0, 
          FileCreateTime: "" 
        },
        momDataState: false
      };
    },
    // 创建多行数据
    createItemList(num) {
      return Array.from({ length: num }, () => this.createItem());
    },
    // 新增一行
    addItem(form) {
      form.list.push(this.createItem());
    },

  // ==============================================
// 🔥 正确：判断当前行 item 有没有 id，不是判断 form
// ==============================================
async removeItem(form, index) {
  const item = form.list[index];
  // 只有当前行有 id 才走后端删除流程
  if (item.id) {
    item.momDataState = true;
    try {
      await this.save_change();
      form.list.splice(index, 1);
    } catch (e) {
      item.momDataState = false;
    }
  } else {
    // 本地新增无id，直接删
    form.list.splice(index, 1);
  }
},

// ==============================================
// 🔥 员工风采：正确获取当前删除项的 ID（从 list 匹配）
// ==============================================
// 员工风采 - 删除当前项（只改当前 item 的状态）
// ==============================================
async handleRemoveStaff(file, fileList) {
  const targetItem = this.form7.list.find(item => item.url === file.url);
  
  // 🔥 只改当前这一项的 momDataState
  if (targetItem?.id) {
    targetItem.momDataState = true;
    try {
      await this.save_change();
      this.form7.list = fileList;
    } catch (e) {
      targetItem.momDataState = false;
    }
  } else {
    this.form7.list = fileList;
  }
},

// ==============================================
// 公司LOGO - 删除当前项（只改当前 item 的状态）
// ==============================================
async handleRemoveCompany(file, fileList) {
  const targetItem = this.form8.list.find(item => item.url === file.url);
  
  // 🔥 只改当前这一项的 momDataState
  if (targetItem?.id) {
    targetItem.momDataState = true;
    try {
      await this.save_change();
      this.form8.list = fileList;
    } catch (e) {
      targetItem.momDataState = false;
    }
  } else {
    this.form8.list = fileList;
  }
},

  // ==============================================
  // 🔥 失焦判空：只有当前行 item 有 id 才保存
  // ==============================================
  async checkItemEmpty(item) {
    if (!item.momChildTitle || item.momChildTitle.trim() === '') {
      if (item.id) {
        item.momDataState = true;
        await this.save_change();
        item.momDataState = false;
      }
    }
  },

    // ==============================================
    // 🔥 4. 党委 / 经营方针 标题失焦判空（有id才保存）
    // ==============================================
    async checkEmpty(form) {
      if (!form.momTitle || form.momTitle.trim() === '') {
        form.momDataState = true;
        if (form.id) {
          await this.save_change();
        }
        form.momDataState = false;
      }
    },


    // 通用文件上传 → 只允许 PDF
    async uploadFile(file, form, index) {
      let loadingInstance = this.$Loading.service();
      const ext = file.file.name.split(".").pop()?.toLowerCase();
      
      // 只允许 PDF
      if (ext !== 'pdf') {
        this.$message.error("只能上传 PDF 文件！");
        loadingInstance.close();
        return;
      }
      if (file.file.size / 1024 / 1024 > 50) {
        this.$message.error("文件大小不能超过 50MB");
        loadingInstance.close();
        return;
      }
      const formData = new FormData();
      formData.append("files", file.file);
      try {
        const res = await axios.post("/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload", formData);
        if (res.status === 200) {
          form.list[index].momPictureId = {
            attachmentId: res.data,
            fileName: file.file.name,
            fileSize: file.file.size,
            FileCreateTime: new Date().toISOString()
          };
          this.$message.success("上传成功");
        }
      } catch (err) {
        this.$message.error(err.response.data.Message||"文件上传失败");
        form.list[index].momPictureId = this.createItem().momPictureId;
      } finally {
        loadingInstance.close();
      }
    },

    // 员工风采 多张图片上传（修复：加 name + url）
    async uploadImg(file, form) {
      let loadingInstance = this.$Loading.service();
      const ext = file.file.name.split(".").pop()?.toLowerCase();
      if (!["png", "jpg", "jpeg", "webp"].includes(ext)) {
        this.$message.error("只能上传png,jpg,jpeg,webp图片！");
        loadingInstance.close();
        return;
      }
      const formData = new FormData();
      formData.append("files", file.file);
      try {
        const res = await axios.post("/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload", formData);
        if (res.status === 200) {
          const url = this.URL+`${res.data}`;
          const newItem = this.createItem();
          newItem.momPictureId = {
            attachmentId: res.data,
            fileName: file.file.name,
            fileSize: file.file.size,
            FileCreateTime: new Date().toISOString()
          };
          newItem.name = file.file.name;
          newItem.url = url;

          form.list.push(newItem);
          this.$message.success("上传成功");
        }
      } catch (err) {
         this.$message.error(err.response.data.Message||"文件上传失败");
      } finally {
        loadingInstance.close();
      }
    },

    // 公司名称 单张图片上传
    async uploadImgSingle(file, form) {
      let loadingInstance = this.$Loading.service();
      const ext = file.file.name.split(".").pop()?.toLowerCase();
      if (!["png", "jpg", "jpeg"].includes(ext)) {
        this.$message.error("只能上传图片！");
        loadingInstance.close();
        return;
      }
      const formData = new FormData();
      formData.append("files", file.file);
      try {
        const res = await axios.post("/api/dgmompt/dgmomgl/v1.0/attachments/mom/file/upload", formData);
        if (res.status === 200) {
          const url = this.URL+`${res.data}`;
          const newItem = this.createItem();
          newItem.momPictureId = {
            attachmentId: res.data,
            fileName: file.file.name,
            fileSize: file.file.size,
            FileCreateTime: new Date().toISOString()
          };
          newItem.name = file.file.name;
          newItem.url = url;

          form.list = [newItem];
          this.$message.success("上传成功");
        }
      } catch (err) {
         this.$message.error(err.response.data.Message||"文件上传失败");
        form.list = [];
      } finally {
        loadingInstance.close();
      }
    },

    // 预览文件
    previewFile(pictureId) {
      this.dialogVisible = true;
      this.previewUrl = this.URL + pictureId.attachmentId;
      this.previewType = ["png", "jpg", "jpeg", "webp"].includes(pictureId.fileName.split(".").pop()?.toLowerCase()) ? "img" : "pdf";
    },
    // 图片上传预览
    handlePreview(file) {
      this.dialogVisible = true;
      this.previewUrl = file.url;
      this.previewType = "img";
    },
  }
};
</script>

<style scoped>
/* 统一上传卡片样式 */
::v-deep .el-upload--picture-card {
  width: 70px !important;
  height: 70px !important;
  display: flex !important;
  align-items: center !important;
  justify-content: center !important;
  flex-shrink: 0;
}
::v-deep .el-upload-list__item {
  width: 70px !important;
  height: 70px !important;
  flex-shrink: 0;
}

/* 公司名称上传后隐藏加号 */
::v-deep .hide-upload-box .el-upload--picture-card {
  display: none !important;
}

/* 模块间距 */
.modalupdate {
  padding-bottom: 20px;
  overflow: auto;

  /* 隐藏滚动条核心代码 */
  -ms-overflow-style: none;  /* IE 和 Edge */
  scrollbar-width: none;     /* Firefox */
}
/* 针对 Chrome/Safari */
.modalupdate::-webkit-scrollbar {
  display: none;
}
</style>