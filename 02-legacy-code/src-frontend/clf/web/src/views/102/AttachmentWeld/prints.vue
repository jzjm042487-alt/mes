<template>
    <div id="pdfdetails">
      <!-- 只保留封面，删掉下面v-for的.table-page整段！！ -->
      <div class="pdfbox" id="page1" style="width:210mm;height:297mm;box-sizing:border-box;border:1px solid #000;">
        <div class="pdfheader_view" style="display:flex;border-bottom:1px solid #000;padding:5px 0;">
          <div style="width:20%;border-right:1px solid #000;"><img :src="logo" style="width:100%;" alt=""></img></div>
          <div style="width:80%;text-align:center;font-weight:bold;font-size:16px;">
            <div>表面焊缝无损检测委托单</div>
            <div style="font-size:12px;">NDT Commissioning form for Surface Welds</div>
          </div>
        </div>
        <div class="pdfheader_view" style="display:flex;border-bottom:1px solid #000;font-size:12px;padding:4px 0;">
          <div style="width:10%;padding:2px;border-right:1px solid #000;">产品工号<br/>Job No</div>
          <div style="width:15%;padding:2px;border-right:1px solid #000;">{{handleRowClickdata.jobNumber}}</div>
          <div style="width:10%;padding:2px;border-right:1px solid #000;">部件图号<br/>Draw No</div>
          <div style="width:15%;padding:2px;border-right:1px solid #000;">{{handleRowClickdata.partDrawingNumber}}</div>
          <div style="width:10%;padding:2px;border-right:1px solid #000;">部件名称<br/>Name</div>
          <div style="width:15%;padding:2px;border-right:1px solid #000;">{{handleRowClickdata.momPartsDrawingName}}</div>
          <div style="width:10%;padding:2px;border-right:1px solid #000;">坡口形式<br/>Grove Form</div>
          <div style="width:15%;padding:2px;">{{handleRowClickdata.groove||'-'}}</div>
        </div>
        <div class="flex" style="flex-wrap:wrap;width: 100%;">
          <div  style="margin:10px;width:30%;" v-for="(item,index) in imagesList" :key="index">
            <img style="width:100%;" :src="item.diagram" alt="">
            <div style="font-size:10px;text-align:center;">{{item.diagramName}}</div>
         </div>
        </div>
        <div  class="pdfheader_view" style="display:flex;border-top:1px solid #000;font-size:12px;padding:4px 0;position: absolute;left: 0;bottom: 0;width:210mm;">
          <div style="width:16.66%;padding:2px;border-right:1px solid #000;">委托单位<br/>Entrusting Party</div>
          <div style="width:16.66%;padding:2px;border-right:1px solid #000;">自贡管子检查站</div>
          <div style="width:16.66%;padding:2px;border-right:1px solid #000;">委托编制人<br/>Prepare</div>
          <div style="width:16.66%;padding:2px;border-right:1px solid #000;">{{userName}}</div>
          <div style="width:16.66%;padding:2px;border-right:1px solid #000;">委托日期<br/>Date</div>
          <div style="width:16.66%;padding:2px;">{{datetime}}</div>
        </div>
      </div>
    </div>
</template>

<script>
import html2canvas from 'html2canvas';
import { jsPDF } from 'jspdf';
import util from '@/utils/utils.js';

export default {
  name: "detail",
  data() {
    return {
        imagesList:[],
        logo:util.imageUrl('9a9fa5b0-19f4-48c7-b249-91536566f6d2'),
      tableChunks:[],
      userName:'',
      datetime:util.datachange2(),
      handleRowClickdata:{},
      tableData:[],
    };
  },
  created() {
    this.getDefaultLoginPersonAndTeam();
  },
  methods: {
    getDefaultChunk(){
    // A4 一页能容纳的最大行数（自动计算，不写死）
    const maxRowsPerPage = 35; // 你可以微调 20~25 之间
    const arr = [];
    for(let i=0;i<this.tableData.length;i+=maxRowsPerPage){
        arr.push(this.tableData.slice(i,i+maxRowsPerPage))
    }
    this.tableChunks = arr;
    },
    getDefaultLoginPersonAndTeam() {
      this.$http.get("/api/dgmompt/dgmomgl/v1.0/bendReporting/bendReportingForWork/getDefaultLoginPersonAndTeam")
        .then(res => {
          if (res.status == 200 && res.data.status == 200 && res.data.data) {
            this.userName = res.data.data[0].employeename;
          }
        });
    },

    // 核心打印方法
    async exportMultiPagePdf() {
  // 1. 开启加载
  this.$Loading.service();

  // 2. 准备数据
  this.getDefaultChunk();
  await new Promise(resolve => setTimeout(resolve, 300));

  const pdf = new jsPDF('p', 'mm', 'a4');
  const pad = 10;
  const contentW = 210 - pad * 2;

  // 3. 渲染封面
  const coverDom = document.querySelector('#page1');
  const coverCanvas = await html2canvas(coverDom, {
    scale: 1.1,
    useCORS: true,
    backgroundColor: '#fff',
    letterRendering: true
  });
  pdf.addImage(coverCanvas.toDataURL('jpeg'), 'JPEG', pad, pad, contentW, coverCanvas.height * (contentW / coverCanvas.width));

  // 4. 渲染表格页
  for (const chunk of this.tableChunks) {
    pdf.addPage();
    const tempWrap = document.createElement('div');
    tempWrap.style.width = '800px';
    tempWrap.style.background = '#fff';
    tempWrap.style.position = 'absolute';
    tempWrap.style.top = '0';
    tempWrap.style.left = '0';
    tempWrap.style.zIndex = '-9999';
    document.body.appendChild(tempWrap);

    const logoUrl = this.logo || '';
    let htmlStr = `
    <div style="width:100%;box-sizing:border-box;border:1px solid #000;">
      <div style="display:flex;align-items:center;height:50px;border-bottom:1px solid #000;">
        <div style="width:20%;height:50px;border-right:1px solid #000;display:flex;align-items:center;justify-content:center;">
          <img src="${logoUrl}" style="max-height:100%;max-width:100%;" alt="">
        </div>
        <div style="width:80%;text-align:center;font-weight:bold;font-size:16px;">
          <div>表面焊缝无损检测委托单</div>
          <div style="font-size:12px;">NDT Commissioning form for Welds</div>
        </div>
      </div>

      <div style="display:flex;font-weight:bold;font-size:12px;padding:4px 0">
        <div style="width:10%;padding:0 2px;border-right:1px solid #000;">产品工号<br/>Job No</div>
        <div style="width:15%;padding:0 2px;border-right:1px solid #000;">${this.handleRowClickdata.jobNumber || ''}</div>
        <div style="width:10%;padding:0 2px;border-right:1px solid #000;">部件图号<br/>Draw No</div>
        <div style="width:15%;padding:0 2px;border-right:1px solid #000;">${this.handleRowClickdata.partDrawingNumber || ''}</div>
        <div style="width:10%;padding:0 2px;border-right:1px solid #000;">部件名称<br/>Name</div>
        <div style="width:15%;padding:0 2px;border-right:1px solid #000;">${this.handleRowClickdata.momPartsDrawingName || ''}</div>
        <div style="width:10%;padding:0 2px;border-right:1px solid #000;">坡口形式<br/>Grove Form</div>
        <div style="width:15%;padding:0 2px;">${this.handleRowClickdata.groove || ''}</div>
      </div>

      <table style="width:100%;border-collapse:collapse;margin-top:0px;font-size:11px;">
        <thead>
          <tr style="background:#f5f7fa;height:30px;">
            <td style="border:1px solid #999;padding:2px;text-align:center;white-space:nowrap;">焊缝类型</td>
            <td style="border:1px solid #999;padding:2px;text-align:center;white-space:nowrap;">母材图号</td>
            <td style="border:1px solid #999;padding:2px;text-align:center;white-space:nowrap;">母材材质</td>
            <td style="border:1px solid #999;padding:2px;text-align:center;white-space:nowrap;">母材规格</td>
            <td style="border:1px solid #999;padding:2px;text-align:center;white-space:nowrap;">子材图号</td>
            <td style="border:1px solid #999;padding:2px;text-align:center;white-space:nowrap;">子材规格</td>
            <td style="border:1px solid #999;padding:2px;text-align:center;white-space:nowrap;">子材材质</td>
            <td style="border:1px solid #999;padding:2px;text-align:center;white-space:nowrap;">检测时机</td>
            <td style="border:1px solid #999;padding:2px;text-align:center;white-space:nowrap;">检测方法</td>
            <td style="border:1px solid #999;padding:2px;text-align:center;white-space:nowrap;">检测比例</td>
            <td style="border:1px solid #999;padding:2px;text-align:center;white-space:nowrap;">标准级别</td>
            <td style="border:1px solid #999;padding:2px;text-align:center;white-space:nowrap;">检测数量</td>
            <td style="border:1px solid #999;padding:2px;text-align:center;white-space:nowrap;">备注</td>
          </tr>
        </thead>
        <tbody>
    `;

    chunk.forEach(row => {
      const specA = (row.baseMetalDiameter || '') + (row.baseMetalThickness || '') || '-';
      const specB = (row.sonMetalDiameter || '') + (row.sonMetalThickness || '') || '-';
      htmlStr += `
        <tr style="height:26px;">
          <td style="border:1px solid #999;padding:2px;text-align:center;word-break:break-all;">${row.weldTypeName||'-'}</td>
          <td style="border:1px solid #999;padding:2px;text-align:center;">${row.pDrawingNumber||'-'}</td>
          <td style="border:1px solid #999;padding:2px;text-align:center;">${row.baseMetal||'-'}</td>
          <td style="border:1px solid #999;padding:2px;text-align:center;">${specA}</td>
          <td style="border:1px solid #999;padding:2px;text-align:center;">${row.sDrawinglNumber||'-'}</td>
          <td style="border:1px solid #999;padding:2px;text-align:center;">${specB}</td>
          <td style="border:1px solid #999;padding:2px;text-align:center;">${row.sonMetal||'-'}</td>
          <td style="border:1px solid #999;padding:2px;text-align:center;">${row.flawNode||'-'}</td>
          <td style="border:1px solid #999;padding:2px;text-align:center;">${row.weldingMethod||'-'}</td>
          <td style="border:1px solid #999;padding:2px;text-align:center;">${row.samplingProportion||'-'}</td>
          <td style="border:1px solid #999;padding:2px;text-align:center;">${row.qcStandardName||'-'}</td>
          <td style="border:1px solid #999;padding:2px;text-align:center;">${row.weldTotalNum||'-'}</td>
          <td style="border:1px solid #999;padding:2px;text-align:center;">${row.remark||'-'}</td>
        </tr>
      `;
    });

    htmlStr += `</tbody></table></div>`;
    tempWrap.innerHTML = htmlStr;

    await new Promise(r => setTimeout(r, 150));
    const canvas = await html2canvas(tempWrap, {
      scale: 1.1,
      useCORS: true,
      backgroundColor: '#fff',
      letterRendering: true
    });
    const scaleRatio = contentW / 800;
    pdf.addImage(canvas.toDataURL('jpeg'), 'JPEG', pad, pad, contentW, canvas.height * scaleRatio);
    document.body.removeChild(tempWrap);
  }

  // ==========================
  // ✅ 下载 PDF（已注释，想用解开即可）
  // ==========================
  pdf.save(`${this.handleRowClickdata.jobNumber}-${this.handleRowClickdata.partDrawingNumber}委托单.pdf`, { returnPromise: true });
  // ==========================
  // ✅ 生成 BASE64 并上传（必执行）
  // ==========================
  this.$Loading.service().close();
  const pdfBase64 = pdf.output('datauristring');
  const taskId = this.tableData.map(item => item.id);
  
  await this.UploadPdf(pdfBase64, taskId);
    },

    // 上传pdf接口 async 
    async UploadPdf(pdfBase64Str, taskId) {
            //res拿到base64的pdf
            const loading = this.$loading({
                lock: true,
                text: "PDF文件上传中...",
                spinner: "el-icon-loading",
            });
           var myfile = this.dataURLtoFile(pdfBase64Str, this.handleRowClickdata.jobNumber + '-' + this.handleRowClickdata.partDrawingNumber + "委托单.pdf");
            const formdata = new FormData();
            formdata.append("files", myfile,"探伤委托单.pdf"); // 文件对象
           const taskIdStr = JSON.stringify(taskId);
           formdata.append("taskIds", taskIdStr);
            // console.log("myfile", myfile);
            let that = this
            let res = await fetch("/api/dgmompt/dgmomgl/v1.0/attachmentWeld/attachmentWeldService/uploadPDFToSZXT", {
                method: "post",
                // headers: {
                //     "Content-Type": "multipart/form-data"
                // },
                 body: formdata
            })
            res.json().then((data) => {
                loading.close();
                if (data.code == 200) {
                    that.$message({ message: 'PDF文件上传成功！', type: 'success' });
                    this.$emit('refreshList');
                } else {
                    this.$notify.error({ title: '上传失败', message: data.message || '系统错误！' });
                }
            }).catch((err) => {
                loading.close();
                this.$notify.error({ title: '上传失败', message: err.message || '系统错误！' });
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
    getBase64(imgUrl) {
            let that = this
            let imgSrc = []
            this.tableData.forEach(item => {
                window.URL = window.URL || window.webkitURL;
                var xhr = new XMLHttpRequest();
                xhr.open("get", item.electronicSignature, true);
                xhr.responseType = "blob";
                xhr.onload = function () {
                    if (this.status == 200) {
                        var blob = this.response;
                        let oFileReader = new FileReader();
                        oFileReader.onloadend = function (e) {
                            item.electronicSignature = e.target.result
                            that.$forceUpdate()
                        };
                        oFileReader.readAsDataURL(blob);
                    }
                }
                xhr.send();
            })
    },
    init(list,datas) {
      this.tableData = [];
      this.$nextTick(() => {
        this.tableData = [...list];
        this.handleRowClickdata = {...datas};
        this.handleRowClickdata.groove = this.tableData.length > 0 ? this.tableData[0].groove || '-' : '-';
      this.imagesList = this.tableData
        .map(item => ({
            diagram: item.diagram,
            diagramName: item.diagramName
        })).filter(item => item.diagram)
        this.getDefaultChunk();
        setTimeout(()=>this.exportMultiPagePdf(),300);
      });
    },
  },
};
</script>
<style scoped lang="scss">
#pdfdetails {
  display: block;
  width: 210mm;   /* 全局固定A4宽度 */
}
#page1 {
  width: 210mm !important;
  height: 305mm !important;
  border: 1px solid #000;
  box-sizing: border-box;
}
.pdf-all-table {
  width: 210mm !important;
  border: 1px solid #000;
  box-sizing: border-box;
}

/* 你的原有样式全部保留，我只改上面 3 个 */
table {
  width: 100% !important;
  margin-top: 0px !important;
  border-collapse: collapse !important;
}
td {
  text-align: center !important;
  padding: 6px 0 !important;
  font-size: 12px !important;
}
thead td {
  background: #f5f7fa !important;
  font-weight: bold !important;
}
.pdfbottom{
  margin-top: auto;
  border-top:1px solid #000;
}
.ppdftables>div{
    border-right: 1px solid #000;
    padding: 5px 1px;
    width: 10%;
    box-sizing: border-box;
}
.ppdftables>div:last-child{
    border-right: none;
}
.ppdftables{
    width: 100%;
    display: flex;
    align-items: center;
    justify-content: flex-start;
    text-align: left;
}
.pdfimg_view_img>img{ 
    width: 100%;
    height: 100%;
    object-fit: cover;
}
.pdfimg_view_img{
    width: 23%;
    height: 200px;
    text-align: center;
    margin: 10px;
}
.pdfimg_view{
    width: 100%;
    display: flex;
    flex-wrap: wrap;
}
.pdfcenter>div:nth-child(odd) {
    width: 10%;
    padding: 5px;
    border-right: 1px solid #000;
    box-sizing: border-box;
}
.pdfcenter>div:nth-child(even) {
    width: 15%;
    padding: 5px;
    border-right: 1px solid #000;
    box-sizing: border-box;
}
.pdfcenter{
    text-align: left;
}
.pdfheader_right{
    width: 80%;
    text-align: center;
    font-weight: bold;
    font-size: 16px;
}
.logoview{
    width: 20%;
    border-right: 1px solid #000;
}
.pdfheader_view{
    width: 100%;
    display: flex;
    justify-content: space-between;
    font-weight: 600;
    border-bottom: 1px solid #000;
    box-sizing: border-box;
}
</style>