import { Injectable } from '@angular/core';
import { CommandContext, BindingData, FrameContext } from '@farris/devkit';
import { FormMessageService, CommandService } from '@farris/command-services';
import { HttpClient, HttpHeaders } from '@angular/common/http';
@Injectable()
export class GSGLHqyCardFormFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private commandService: CommandService,
    private msgService: FormMessageService,
    private http: HttpClient,
  ) { }
  noCacheHeaders = new HttpHeaders({
    'Cache-Control': 'no-cache, no-store, must-revalidate, post-check=0, pre-check=0',
    'Pragma': 'no-cache',
    'Expires': '0'
  });
  /**
   * 保存创建用户
   * @remarks 
   * @returns 
   */
  savecreateuser(phone): any {
    //暂时写死公司管理员(系统组织) :a4faa9e0-b68f-96de-38d4-d790703ed363
    //获取当前行的数据信息
    const bindingData = this.frameContext.bindingData;
    // 获取当前FrameComponent的UI层绑定的BindingList的当前行对象（一个BindingObject对象）
    const createpop = bindingData.list.currentItem['momCompanyCode']
    // 公司名称
    const createpop1 = bindingData.list.currentItem['momCompanyName']
    // console.log("公司名称", createpop1)
    const url = '/api/runtime/sys/v1.0/users';
    //动作
    const actionMy = this.frameContext.uiState["action"]//==="LoadAndView1"
    const body = {
      "id": "",
      "tenantId": "",
      "code": `${createpop}admin`,
      "name": `${createpop}admin`,
      "sysOrgId": "a4faa9e0-b68f-96de-38d4-d790703ed363",
      "sysOrgName": "公司管理员",
      "secLevel": "", // CONFIDENTIAL=机密，INTERNAL=内部，PUBLIC=公开，SECRET=秘密
      "creator": "",
      "note": "",
      "sex": "1",//int类型，1=男，2=女，
      "orderNum": "", //int类型
      "userExtend": //用户联系方式，可空
      {
        "userId": "",
        "email": "",
        "phone": "",
        "mobilePhone": "",
        "idCard": "",
        "address": "",
        "weChat": ""
      },
      assGroup: //用户隶属分组，可空
        [
          {
            "id": "47f65ab6-1e7a-ad2c-588a-d9cee374cec8",
            "code": "GLYH",
            "name": "管理用户"
          }
        ]
    };
    // console.log(66,createpop1 == null,createpop1)
    if (!createpop1) {

      return this.msgService.error("公司名称不能为空！");

    }
    //校验手机号
    let phoneflag;
    if (phone == '' || phone == null) {
      phoneflag = true;
    } else if (phone != '') {
      phoneflag = /^1[3-9]\d{9}$/.test(phone);
      if(phoneflag==false){
       return this.msgService.error("请输入11位手机号!")
      }
    };
    if (createpop1 && phoneflag) {
      // //调用系统保存方法
      this.commandService.execute("Save1").subscribe(() => {
        //创建用户，如果为空或者用户重复就只执行保存关闭命令
        let res = fetch(url, { body: JSON.stringify(body), method: "post", headers: { 'Content-Type': 'application/json' } }).then(response => response.json())
          .then(data => {
            console.log("请求数据", data)
            //状态是"LoadAndView1"实际是新增才弹
            if (data["Message"] === "用户编号重复！" && actionMy === "LoadAndView1") {
              this.msgService.error("用户编号重复,该用户已经存在！");
            }
            if (data["code"] === `${createpop}admin`) {
              this.msgService.info("用户创建成功!");
              this.commandService.execute("rootviewmodelClose1")
            }
          })
      });
    }


  }

}
