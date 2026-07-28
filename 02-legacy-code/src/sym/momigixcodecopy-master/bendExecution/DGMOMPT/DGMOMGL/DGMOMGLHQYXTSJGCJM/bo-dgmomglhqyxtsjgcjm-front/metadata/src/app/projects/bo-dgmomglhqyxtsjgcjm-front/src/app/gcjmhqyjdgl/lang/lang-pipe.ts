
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyxtsjgcjm-front/gcjmhqyjdgl/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"button-view":"查看","momBaseCompany_d302705b_uyle":"所属公司","QueryScheme/query-scheme-1/d302705b-56d7-4928-a839-a7569fc63480":"所属公司","QueryScheme/query-scheme-1/d302705b-56d7-4928-a839-a7569fc63480/placeHolder":"","momBaseCompany_MomBaseCompany_MomCompanyName_c1187ed0_9ijy":"所属公司","associatedCompony_AssociatedCompony_MomCompanyName_16996d97_7u8u":"所属公司","momBaseCompany_MomBaseCompany_MomCompanyName_c1187ed0_0gxm":"公司名称","momBaseCompany_d302705b_418t":"所属公司","QueryScheme/query-scheme-1/0011fb00-74ca-4088-b1bd-6dd3d07248a1":"基地负责人","QueryScheme/query-scheme-1/0011fb00-74ca-4088-b1bd-6dd3d07248a1/placeHolder":"","momBaseLeader_0011fb00_eo1m":"基地负责人","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/e3481224-eebe-4445-99ae-3aea37ffb48f":"主键","QueryScheme/query-scheme-1/e3481224-eebe-4445-99ae-3aea37ffb48f/placeHolder":"","QueryScheme/query-scheme-1/47bd0490-7a7e-4bd3-bfdd-6347435c41a2":"版本","QueryScheme/query-scheme-1/47bd0490-7a7e-4bd3-bfdd-6347435c41a2/placeHolder":"","QueryScheme/query-scheme-1/61a36607-5964-45a3-af24-41466f6b023e":"基地编码","QueryScheme/query-scheme-1/61a36607-5964-45a3-af24-41466f6b023e/placeHolder":"","QueryScheme/query-scheme-1/8e4cbad6-493c-4d4e-86af-50ac5e4b1b83":"基地名称","QueryScheme/query-scheme-1/8e4cbad6-493c-4d4e-86af-50ac5e4b1b83/placeHolder":"","QueryScheme/query-scheme-1/1043e673-c2ca-4a28-82f1-dee4e0b690e0":"基地地址","QueryScheme/query-scheme-1/1043e673-c2ca-4a28-82f1-dee4e0b690e0/placeHolder":"","QueryScheme/query-scheme-1/18b13d53-e921-4c06-a005-570d7e0073e1":"备用字段1","QueryScheme/query-scheme-1/18b13d53-e921-4c06-a005-570d7e0073e1/placeHolder":"","QueryScheme/query-scheme-1/70af2dd5-dc79-4f05-b642-321da8c5b6e9":"备用字段2","QueryScheme/query-scheme-1/70af2dd5-dc79-4f05-b642-321da8c5b6e9/placeHolder":"","QueryScheme/query-scheme-1/6cdb0e4d-9761-4d77-ae80-6217885c0bf9":"备用字段3","QueryScheme/query-scheme-1/6cdb0e4d-9761-4d77-ae80-6217885c0bf9/placeHolder":"","QueryScheme/query-scheme-1/498f3a92-3227-491a-b204-532fd417f9b9":"备用字段4","QueryScheme/query-scheme-1/498f3a92-3227-491a-b204-532fd417f9b9/placeHolder":"","QueryScheme/query-scheme-1/bb9fc752-fb81-4b11-87f2-b8ed53214f97":"备用字段5","QueryScheme/query-scheme-1/bb9fc752-fb81-4b11-87f2-b8ed53214f97/placeHolder":"","QueryScheme/query-scheme-1/5a1a7e1f-c029-4eda-bd3d-d14d216c2e17":"备用字段6","QueryScheme/query-scheme-1/5a1a7e1f-c029-4eda-bd3d-d14d216c2e17/placeHolder":"","QueryScheme/query-scheme-1/68b274e7-8f58-4b3e-80a9-58356fad933a":"备用字段7","QueryScheme/query-scheme-1/68b274e7-8f58-4b3e-80a9-58356fad933a/placeHolder":"","QueryScheme/query-scheme-1/60d541e6-9228-4a28-a9ca-4a5f70f9498b":"备用字段8","QueryScheme/query-scheme-1/60d541e6-9228-4a28-a9ca-4a5f70f9498b/placeHolder":"","QueryScheme/query-scheme-1/f29c968d-bb29-4fb8-a4bb-1d65aea90bc9":"备用字段9","QueryScheme/query-scheme-1/f29c968d-bb29-4fb8-a4bb-1d65aea90bc9/placeHolder":"","QueryScheme/query-scheme-1/d8733f5c-648a-406e-bb7f-478779b381fb":"备用字段10","QueryScheme/query-scheme-1/d8733f5c-648a-406e-bb7f-478779b381fb/placeHolder":"","QueryScheme/query-scheme-1/a1aa2a1c-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/a1aa2a1c-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/a1aa2a1c-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/a1aa2a1c-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/a1aa2a1c-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/a1aa2a1c-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/a1aa2a1c-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/a1aa2a1c-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/f930569e-8521-492e-954d-25cc09cf98fc":"是否弃用(0:否，1: 是)","QueryScheme/query-scheme-1/f930569e-8521-492e-954d-25cc09cf98fc/placeHolder":"","QueryScheme/query-scheme-1/f930569e-8521-492e-954d-25cc09cf98fc/control/enumValues/0":"是","QueryScheme/query-scheme-1/f930569e-8521-492e-954d-25cc09cf98fc/control/enumValues/1":"否","QueryScheme/query-scheme-1/36c6f57f-2bed-42c3-9382-8bc58bc4b13a":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/36c6f57f-2bed-42c3-9382-8bc58bc4b13a/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"基地管理表单","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-delete":"删除","toolBarItem-avtv":"删除","page-main":"","modalcontainer_2433":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momBaseCode_61a36607_8h0k":"基地编码","momBaseName_8e4cbad6_q2cs":"基地名称","momBaseAddress_1043e673_hxae":"基地地址","momBaseLeader_MomBaseLeader_Name_39a7222e_b3h6":"基地负责人","associatedCompony_AssociatedCompony_MomCompanyName_16996d97_xyr7":"所属公司","momCreateEdit_CreatedBy_a1aa2a1c_sam8":"创建人","momCreateEdit_CreatedOn_a1aa2a1c_g8b0":"创建时间","momCreateEdit_LastChangedBy_a1aa2a1c_yaz9":"最后修改人","momCreateEdit_LastChangedOn_a1aa2a1c_0dx5":"最后修改时间","modalcontainer_2433_gcjmhqyjdglcardform_header-extend-container":"","modalcontainer_2433_gcjmhqyjdglcardform_header-extend-template":"","modalcontainer_2433_gcjmhqyjdglcardform_main-extend":"","modalcontainer_2433_gcjmhqyjdglcardform_main-extend-template":"","modalcontainer_2433_gcjmhqyjdglcardform_TextBox/momBaseCompany_7fe56802_73l7/placeHolder":"","modalcontainer_2433_gcjmhqyjdglcardform_momCreateEdit_CreatedBy_66752fc5_ih1o":"创建人","modalcontainer_2433_gcjmhqyjdglcardform_TextBox/momCreateEdit_CreatedBy_66752fc5_ih1o/placeHolder":"","modalcontainer_2433_gcjmhqyjdglcardform_momCreateEdit_CreatedOn_66752fc5_4gtp":"创建时间","modalcontainer_2433_gcjmhqyjdglcardform_DateBox/momCreateEdit_CreatedOn_66752fc5_4gtp/placeHolder":"","modalcontainer_2433_gcjmhqyjdglcardform_momCreateEdit_LastChangedBy_66752fc5_94ga":"最后修改人","modalcontainer_2433_gcjmhqyjdglcardform_TextBox/momCreateEdit_LastChangedBy_66752fc5_94ga/placeHolder":"","modalcontainer_2433_gcjmhqyjdglcardform_momCreateEdit_LastChangedOn_66752fc5_56ud":"最后修改时间","modalcontainer_2433_gcjmhqyjdglcardform_DateBox/momCreateEdit_LastChangedOn_66752fc5_56ud/placeHolder":"","modalcontainer_2433_gcjmhqyjdglcardform_momBaseCompany_7fe56802_73l7":"所属公司","modalcontainer_2433_gcjmhqyjdglcardform_LookupEdit/momBaseCompany_7fe56802_73l7/placeHolder":"","modalcontainer_2433_gcjmhqyjdglcardform_LookupEdit/momBaseCompany_7fe56802_73l7/dialogTitle":"","modalcontainer_2433_gcjmhqyjdglcardform_momBaseCompany_MomBaseCompany_MomCompanyName_5d961bd5_nesz":"公司名称","modalcontainer_2433_gcjmhqyjdglcardform_LookupEdit/momBaseCompany_MomBaseCompany_MomCompanyName_5d961bd5_nesz/placeHolder":"","modalcontainer_2433_gcjmhqyjdglcardform_LookupEdit/momBaseCompany_MomBaseCompany_MomCompanyName_5d961bd5_nesz/dialogTitle":"","modalcontainer_2433_gcjmhqyjdglcardform_associatedCompony_AssociatedCompony_MomCompanyName_45cba777_rcjc":"公司名称","modalcontainer_2433_gcjmhqyjdglcardform_LookupEdit/associatedCompony_AssociatedCompony_MomCompanyName_45cba777_rcjc/placeHolder":"","modalcontainer_2433_gcjmhqyjdglcardform_LookupEdit/associatedCompony_AssociatedCompony_MomCompanyName_45cba777_rcjc/dialogTitle":"","modalcontainer_2433_gcjmhqyjdglcardform_momBaseCompany_MomBaseCompany_MomCompanyName_5d961bd5_h18w":"公司名称","modalcontainer_2433_gcjmhqyjdglcardform_LookupEdit/momBaseCompany_MomBaseCompany_MomCompanyName_5d961bd5_h18w/placeHolder":"","modalcontainer_2433_gcjmhqyjdglcardform_LookupEdit/momBaseCompany_MomBaseCompany_MomCompanyName_5d961bd5_h18w/dialogTitle":"","modalcontainer_2433_gcjmhqyjdglcardform_momBaseCompany_7fe56802_ysrj":"所属公司","modalcontainer_2433_gcjmhqyjdglcardform_LookupEdit/momBaseCompany_7fe56802_ysrj/placeHolder":"","modalcontainer_2433_gcjmhqyjdglcardform_LookupEdit/momBaseCompany_7fe56802_ysrj/dialogTitle":"","modalcontainer_2433_gcjmhqyjdglcardform_TextBox/momBaseLeader_4e757cf6_ksll/placeHolder":"","modalcontainer_2433_gcjmhqyjdglcardform_momBaseLeader_4e757cf6_ksll":"基地负责人","modalcontainer_2433_gcjmhqyjdglcardform_LookupEdit/momBaseLeader_4e757cf6_ksll/placeHolder":"","modalcontainer_2433_gcjmhqyjdglcardform_LookupEdit/momBaseLeader_4e757cf6_ksll/dialogTitle":"","modalcontainer_2433_gcjmhqyjdglcardform_root-component":"","modalcontainer_2433_gcjmhqyjdglcardform_root-layout":"","modalcontainer_2433_gcjmhqyjdglcardform_page-layout":"","modalcontainer_2433_gcjmhqyjdglcardform_page-container":"","modalcontainer_2433_gcjmhqyjdglcardform_page-header":"","modalcontainer_2433_gcjmhqyjdglcardform_header-nav":"","modalcontainer_2433_gcjmhqyjdglcardform_header-title-container":"","modalcontainer_2433_gcjmhqyjdglcardform_page-header-title":"","modalcontainer_2433_gcjmhqyjdglcardform_title":"基地管理维护表单","modalcontainer_2433_gcjmhqyjdglcardform_page-header-toolbar":"","modalcontainer_2433_gcjmhqyjdglcardform_button-add":"新增","modalcontainer_2433_gcjmhqyjdglcardform_button-edit":"编辑","modalcontainer_2433_gcjmhqyjdglcardform_basic-form-component-ref":"","modalcontainer_2433_gcjmhqyjdglcardform_footer-buttons":"","modalcontainer_2433_gcjmhqyjdglcardform_button-save":"保存","modalcontainer_2433_gcjmhqyjdglcardform_button-cancel":"取消","modalcontainer_2433_gcjmhqyjdglcardform_basic-form-component":"","modalcontainer_2433_gcjmhqyjdglcardform_basic-form-section":"","modalcontainer_2433_gcjmhqyjdglcardform_Section/basic-form-section/mainTitle":"填报信息","modalcontainer_2433_gcjmhqyjdglcardform_Section/basic-form-section/subTitle":"","modalcontainer_2433_gcjmhqyjdglcardform_basic-form-layout":"","modalcontainer_2433_gcjmhqyjdglcardform_momBaseCode_50863fc9_jvoi":"基地编码","modalcontainer_2433_gcjmhqyjdglcardform_TextBox/momBaseCode_50863fc9_jvoi/placeHolder":"","modalcontainer_2433_gcjmhqyjdglcardform_momBaseName_292f54d2_pf77":"基地名称","modalcontainer_2433_gcjmhqyjdglcardform_TextBox/momBaseName_292f54d2_pf77/placeHolder":"","modalcontainer_2433_gcjmhqyjdglcardform_momBaseAddress_0bcbbc6f_1izs":"基地地址","modalcontainer_2433_gcjmhqyjdglcardform_TextBox/momBaseAddress_0bcbbc6f_1izs/placeHolder":"","modalcontainer_2433_gcjmhqyjdglcardform_momBaseLeader_MomBaseLeader_Name_545c1091_r32m":"基地负责人","modalcontainer_2433_gcjmhqyjdglcardform_LookupEdit/momBaseLeader_MomBaseLeader_Name_545c1091_r32m/placeHolder":"","modalcontainer_2433_gcjmhqyjdglcardform_LookupEdit/momBaseLeader_MomBaseLeader_Name_545c1091_r32m/dialogTitle":"","modalcontainer_2433_gcjmhqyjdglcardform_associatedCompony_AssociatedCompony_MomCompanyName_45cba777_br4s":"所属公司","modalcontainer_2433_gcjmhqyjdglcardform_LookupEdit/associatedCompony_AssociatedCompony_MomCompanyName_45cba777_br4s/placeHolder":"","modalcontainer_2433_gcjmhqyjdglcardform_LookupEdit/associatedCompony_AssociatedCompony_MomCompanyName_45cba777_br4s/dialogTitle":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyxtsjgcjm-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "gcjmhqyjdgl/" + langCode + ".json";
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
