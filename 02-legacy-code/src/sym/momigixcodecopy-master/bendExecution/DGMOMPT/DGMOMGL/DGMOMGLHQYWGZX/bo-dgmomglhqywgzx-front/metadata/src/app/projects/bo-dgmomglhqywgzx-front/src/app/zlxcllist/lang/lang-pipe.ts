
import { Pipe, PipeTransform, Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';
import { Resolve, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { Observable, of } from 'rxjs';
import { catchError, switchMap } from "rxjs/operators";
import { HttpClient } from '@angular/common/http';
import { DomSanitizer} from '@angular/platform-browser';
import { BasePathService } from '@farris/rtf';
export function createTranslateLoader(http: HttpClient,version:string) {
  let versionSuffix = "";
  if (version) {
    versionSuffix = "?v=" + version;
  }
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgzx-front/zlxcllist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"质量宣传栏列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","main-container":"","content-splitter":"","content-list":"","left-data-grid-component-ref":"","content-main":"","right-data-grid-component-ref":"","left-data-grid-component":"","left-data-grid-section":"","Section/left-data-grid-section/mainTitle":"","Section/left-data-grid-section/subTitle":"","list-filter-container-91wn":"","list-filter-91wn":"","ListFilter/list-filter-91wn/c1dbe577-c669-407b-8726-d27bf3d6224f":"主键","ListFilter/list-filter-91wn/c1dbe577-c669-407b-8726-d27bf3d6224f/placeHolder":"","ListFilter/list-filter-91wn/51613f01-3133-4122-b70c-4ad4607f4ea1":"标题","ListFilter/list-filter-91wn/51613f01-3133-4122-b70c-4ad4607f4ea1/placeHolder":"","ListFilter/list-filter-91wn/564ac317-8ece-4753-a4c4-11280eafba6a":"模块标识","ListFilter/list-filter-91wn/564ac317-8ece-4753-a4c4-11280eafba6a/placeHolder":"","ListFilter/list-filter-91wn/clearSelectedText":"清空筛选","left-data-grid":"","DataGrid/left-data-grid/lineNumberTitle":"","DataGrid/left-data-grid/OperateEditButton":"编辑","DataGrid/left-data-grid/OperateDeleteButton":"删除","DataGrid/left-data-grid/OperateColumn":"操作","id_c1dbe577_0dl2":"主键","version_a3c9d894_w1ka":"版本","billStatus_BillState_4c40162c_r690":"状态","GridField/billStatus_BillState_4c40162c_r690/enumData/Billing":"制单","GridField/billStatus_BillState_4c40162c_r690/enumData/SubmitApproval":"提交审批","GridField/billStatus_BillState_4c40162c_r690/enumData/Approved":"审批通过","GridField/billStatus_BillState_4c40162c_r690/enumData/ApprovalNotPassed":"审批不通过","processInstance_ProcessInstance_4a862586_ir5z":"流程实例","momDataState_059a8f33_mqua":"数据状态(0:有效，1:无效)","GridField/momDataState_059a8f33_mqua/formatter/trueText":"是","GridField/momDataState_059a8f33_mqua/formatter/falseText":"否","momCreateEdit_CreatedBy_041b5ada_6du9":"创建人","momCreateEdit_CreatedOn_041b5ada_wwa8":"创建时间","momCreateEdit_LastChangedBy_041b5ada_2hfd":"最后修改人","momCreateEdit_LastChangedOn_041b5ada_cgl9":"最后修改时间","momCreateEdit_CreatedById_041b5ada_vgoh":"创建人ID","momCreateEdit_LastChangedById_041b5ada_nspe":"最后修改人ID","momTitle_51613f01_tjc8":"标题","momModelSort_564ac317_jiui":"模块标识","right-data-grid-component":"","right-data-grid-section":"","Section/right-data-grid-section/mainTitle":"","Section/right-data-grid-section/subTitle":"","right-data-grid":"","DataGrid/right-data-grid/lineNumberTitle":"","DataGrid/right-data-grid/OperateEditButton":"编辑","DataGrid/right-data-grid/OperateDeleteButton":"删除","DataGrid/right-data-grid/OperateColumn":"操作","id_554229ee_lle6":"主键","parentID_b09707ac_lxpk":"上级对象主键","momDataState_e07c2851_t514":"数据状态(0:有效，1:无效)","GridField/momDataState_e07c2851_t514/formatter/trueText":"是","GridField/momDataState_e07c2851_t514/formatter/falseText":"否","momCreateEdit_CreatedBy_4a93b38f_snrf":"创建人","momCreateEdit_CreatedOn_4a93b38f_g6g4":"创建时间","momCreateEdit_LastChangedBy_4a93b38f_ji8r":"最后修改人","momCreateEdit_LastChangedOn_4a93b38f_ur9n":"最后修改时间","momCreateEdit_CreatedById_4a93b38f_7rto":"创建人ID","momCreateEdit_LastChangedById_4a93b38f_iexy":"最后修改人ID","momChildTitle_0f42c545_k9v5":"子标题","momPictureId_AttachmentId_fca94be6_rtuz":"附件Id","momPictureId_FileName_fca94be6_wn5e":"附件名称","momPictureId_FileSize_fca94be6_77yu":"附件大小","momPictureId_FileCreateTime_fca94be6_r79a":"附件上传时间","momLinkInformation_c189c197_1nj5":"链接信息"}};
export const scope = "";

@Pipe({ name: 'lang' })
export class LangPipe implements PipeTransform {
  constructor(private translate: TranslateService, private http: HttpClient) { }
  transform(key: string, langCode: string, defaultValue?: string, useScope?: boolean) {
    if(useScope === true && scope) {
      key = scope + "_" + key;
    }
    
    const translateValue = this.translate.instant(key);
    if (translateValue == "JitI18nDefaultValue") {
      return defaultValue ? defaultValue : "";
    }

    return translateValue;
  }
}
@Pipe({ name: 'safeHtml' })
export class SafeHtmlPipe implements PipeTransform {
  constructor(private sanitizer: DomSanitizer) { }
  transform(url) {
    if (!url) {
      url = "";
    }
    return this.sanitizer.bypassSecurityTrustResourceUrl(url);
  }
}
@Injectable()
export class LangService {
  constructor(private translate: TranslateService) { }
  transform(key: string, langCode: string, defaultValue?: string, useScope?: boolean) {
    if(useScope === true && scope) {
      key = scope + "_" + key;
    }
    
    const translateValue = this.translate.instant(key);
    if (translateValue == "JitI18nDefaultValue") {
      return defaultValue ? defaultValue : "";
    }

    return translateValue;
  }

  getCurrentLanguage() {
    return this.translate.currentLang;
  }

}

@Injectable()
export class TranslateResolveService implements Resolve<any>{

  constructor(private translate: TranslateService, private http: HttpClient) {
    translate.defaultLang = 'zh-CHS';
    translate.setTranslation('zh-CHS', lang['zh-CHS']);
  }

  resolve(route: ActivatedRouteSnapshot, state: RouterStateSnapshot): Observable<any> {
    let langCode = localStorage.getItem('languageCode');
    if (!langCode) {
      langCode = "zh-CHS";
    }
    if (langCode == "zh-CHS" || (this.translate.defaultLang === langCode && this.translate.currentLoader == createTranslateLoader(this.http,null))) {
      this.translate.setTranslation('zh-CHS', lang['zh-CHS']);
      return of(this.translate[langCode]);
    } else {
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgzx-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "zlxcllist/" + langCode + ".json";
          data.forEach((item) => {
            if (item.category == "i18n" && item.key == versionKey) {
              currentVersion = item.value;
            }
          });
        }

        this.translate.defaultLang = langCode;
        this.translate.currentLang = langCode;
        this.translate.currentLoader = createTranslateLoader(this.http, currentVersion);

    let tran = this.translate.getTranslation(langCode).pipe(catchError(err => {
      console.error("read resource file failed,please check!!! "+ err);
      return of(err);
    }));
    return tran;
      }));
      return httpOb;
    }
  }
}
