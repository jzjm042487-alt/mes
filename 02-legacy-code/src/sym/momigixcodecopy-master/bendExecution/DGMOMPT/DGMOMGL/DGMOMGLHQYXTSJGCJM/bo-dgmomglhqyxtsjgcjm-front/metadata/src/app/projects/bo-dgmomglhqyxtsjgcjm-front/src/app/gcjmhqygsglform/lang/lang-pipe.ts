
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyxtsjgcjm-front/gcjmhqygsglform/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momSerialNumber_df5659c6_qvzh":"序号","momDate_0c3f59c7_7lw6":"创建时间","momBy3_CreatedOn_59ffd568_78og":"创建时间","toolBarItem-beqa":"测试","toolBarItem-b85m":"按钮","toolBarItem-0zyk":"按钮","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/2ab8c6bf-f945-4b27-9883-bcda8731a34f":"主键","QueryScheme/query-scheme-1/2ab8c6bf-f945-4b27-9883-bcda8731a34f/placeHolder":"","QueryScheme/query-scheme-1/c0f516e6-dca0-4f2e-94f7-89e8cfa14d5e":"版本","QueryScheme/query-scheme-1/c0f516e6-dca0-4f2e-94f7-89e8cfa14d5e/placeHolder":"","QueryScheme/query-scheme-1/0c47304d-0101-468f-ae3f-40c76c0f06b0":"状态","QueryScheme/query-scheme-1/0c47304d-0101-468f-ae3f-40c76c0f06b0/placeHolder":"","QueryScheme/query-scheme-1/0c47304d-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing":"制单","QueryScheme/query-scheme-1/0c47304d-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval":"提交审批","QueryScheme/query-scheme-1/0c47304d-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved":"审批通过","QueryScheme/query-scheme-1/0c47304d-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed":"审批不通过","QueryScheme/query-scheme-1/0365eccb-ad8f-4da3-a430-c8a7f2162135":"流程实例","QueryScheme/query-scheme-1/0365eccb-ad8f-4da3-a430-c8a7f2162135/placeHolder":"","QueryScheme/query-scheme-1/df5659c6-73d0-4ec0-ba54-18f6160315a0":"序号","QueryScheme/query-scheme-1/df5659c6-73d0-4ec0-ba54-18f6160315a0/placeHolder":"","QueryScheme/query-scheme-1/65b2d74e-2d1d-49ac-9f18-da4cc2111e29":"公司编码","QueryScheme/query-scheme-1/65b2d74e-2d1d-49ac-9f18-da4cc2111e29/placeHolder":"","QueryScheme/query-scheme-1/778f70fd-2949-4f98-852e-53e339d5c396":"公司名称","QueryScheme/query-scheme-1/778f70fd-2949-4f98-852e-53e339d5c396/placeHolder":"","QueryScheme/query-scheme-1/5eed04c3-d7b9-46e3-82fd-d2df5d14cab0":"公司地址","QueryScheme/query-scheme-1/5eed04c3-d7b9-46e3-82fd-d2df5d14cab0/placeHolder":"","QueryScheme/query-scheme-1/f9178cd0-f42b-4851-ac0c-16a4c949ab04":"公司电话","QueryScheme/query-scheme-1/f9178cd0-f42b-4851-ac0c-16a4c949ab04/placeHolder":"","QueryScheme/query-scheme-1/09e4e668-92f8-437c-94c3-27e2b23a7c46":"公司类型","QueryScheme/query-scheme-1/09e4e668-92f8-437c-94c3-27e2b23a7c46/placeHolder":"","QueryScheme/query-scheme-1/09e4e668-92f8-437c-94c3-27e2b23a7c46/control/enumValues/0":"核心公司","QueryScheme/query-scheme-1/09e4e668-92f8-437c-94c3-27e2b23a7c46/control/enumValues/1":"外委公司","QueryScheme/query-scheme-1/09e4e668-92f8-437c-94c3-27e2b23a7c46/control/enumValues/2":"外协公司","QueryScheme/query-scheme-1/f9f5a9bf-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/f9f5a9bf-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/f9f5a9bf-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/f9f5a9bf-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/f9f5a9bf-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/f9f5a9bf-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/f9f5a9bf-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/f9f5a9bf-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/9c3fb4e9-8894-4109-83b5-671208422f81":"备用1","QueryScheme/query-scheme-1/9c3fb4e9-8894-4109-83b5-671208422f81/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"公司管理","page-header-toolbar":"","button-add":"新增","button-edit":"修改","button-view":"查看","button-delete":"删除","toolBarItem-g8yu":"关联页面","toolBarItem-t00h":"删除","page-main":"","modalcontainer_9626":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momCompanyCode_65b2d74e_2kux":"公司编码","momCompanyName_778f70fd_a99b":"公司名称","momCompanyAddress_5eed04c3_4gve":"公司地址","momCompanyTel_f9178cd0_ukqn":"公司电话","momCompanyType_09e4e668_vt5e":"公司类型","GridField/momCompanyType_09e4e668_vt5e/enumData/0":"核心公司","GridField/momCompanyType_09e4e668_vt5e/enumData/1":"外委公司","GridField/momCompanyType_09e4e668_vt5e/enumData/2":"外协公司","momCreate_CreatedBy_f9f5a9bf_zhov":"创建人","momCreate_CreatedOn_f9f5a9bf_rhht":"创建时间","momCreate_LastChangedBy_f9f5a9bf_w505":"最后修改人","momCreate_LastChangedOn_f9f5a9bf_5bta":"最后修改时间","modalcontainer_9626_gsglhqycardform_momDate_8982e793_5h61":"创建时间","modalcontainer_9626_gsglhqycardform_DateBox/momDate_8982e793_5h61/placeHolder":"","modalcontainer_9626_gsglhqycardform_toolBarItem-lkq4":"测试","modalcontainer_9626_gsglhqycardform_root-component":"","modalcontainer_9626_gsglhqycardform_root-layout":"","modalcontainer_9626_gsglhqycardform_page-layout":"","modalcontainer_9626_gsglhqycardform_page-container":"","modalcontainer_9626_gsglhqycardform_page-header":"","modalcontainer_9626_gsglhqycardform_header-nav":"","modalcontainer_9626_gsglhqycardform_header-title-container":"","modalcontainer_9626_gsglhqycardform_page-header-title":"","modalcontainer_9626_gsglhqycardform_title":"公司管理维护","modalcontainer_9626_gsglhqycardform_page-header-toolbar":"","modalcontainer_9626_gsglhqycardform_button-add":"新增","modalcontainer_9626_gsglhqycardform_button-edit":"编辑","modalcontainer_9626_gsglhqycardform_basic-form-component-ref":"","modalcontainer_9626_gsglhqycardform_footer-buttons":"","modalcontainer_9626_gsglhqycardform_button-save":"保存","modalcontainer_9626_gsglhqycardform_button-cancel":"取消","modalcontainer_9626_gsglhqycardform_basic-form-component":"","modalcontainer_9626_gsglhqycardform_basic-form-section":"","modalcontainer_9626_gsglhqycardform_Section/basic-form-section/mainTitle":"填报信息","modalcontainer_9626_gsglhqycardform_Section/basic-form-section/subTitle":"","modalcontainer_9626_gsglhqycardform_basic-form-layout":"","modalcontainer_9626_gsglhqycardform_momCompanyCode_1cfa60d8_0tcy":"公司编码","modalcontainer_9626_gsglhqycardform_TextBox/momCompanyCode_1cfa60d8_0tcy/placeHolder":"","modalcontainer_9626_gsglhqycardform_momCompanyName_c6c6d820_j6h7":"公司名称","modalcontainer_9626_gsglhqycardform_TextBox/momCompanyName_c6c6d820_j6h7/placeHolder":"","modalcontainer_9626_gsglhqycardform_momCompanyAddress_4ae0799e_hvdm":"公司地址","modalcontainer_9626_gsglhqycardform_TextBox/momCompanyAddress_4ae0799e_hvdm/placeHolder":"","modalcontainer_9626_gsglhqycardform_momCompanyTel_7165b056_c1sa":"公司电话","modalcontainer_9626_gsglhqycardform_TextBox/momCompanyTel_7165b056_c1sa/placeHolder":"","modalcontainer_9626_gsglhqycardform_momCompanyType_d4fd1f51_tphx":"公司类型","modalcontainer_9626_gsglhqycardform_EnumField/momCompanyType_d4fd1f51_tphx/placeHolder":"","modalcontainer_9626_gsglhqycardform_EnumField/momCompanyType_d4fd1f51_tphx/enumData/0":"核心公司","modalcontainer_9626_gsglhqycardform_EnumField/momCompanyType_d4fd1f51_tphx/enumData/1":"外委公司","modalcontainer_9626_gsglhqycardform_EnumField/momCompanyType_d4fd1f51_tphx/enumData/2":"外协公司"}};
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
          const versionKey = "gcjmhqygsglform/" + langCode + ".json";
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
