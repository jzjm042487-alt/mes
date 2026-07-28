
import { Pipe, PipeTransform, Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';
import { Resolve, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { Observable, of } from 'rxjs';
import { catchError, switchMap } from "rxjs/operators";
import { HttpClient } from '@angular/common/http';
import { DomSanitizer} from '@angular/platform-browser';
export function createTranslateLoader(http: HttpClient,version:string) {
  let versionSuffix = "";
  if (version) {
    versionSuffix = "?v=" + version;
  }
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgjtwh-front/dgmomglhqywgjt/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momLeftStrSecLength_5894cd0b_es72":"左侧直段长度","momRightStrSecLength_b988dd2e_6fo2":"右侧直段长度","momBendingRadius_06967861_tomf":"弯曲半径","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/00a62bd4-7565-4384-a804-45e304fab601":"主键","QueryScheme/query-scheme-1/00a62bd4-7565-4384-a804-45e304fab601/placeHolder":"","QueryScheme/query-scheme-1/0c3d1a8e-ec19-4268-b3a4-16470771da0a":"版本","QueryScheme/query-scheme-1/0c3d1a8e-ec19-4268-b3a4-16470771da0a/placeHolder":"","QueryScheme/query-scheme-1/5f608d9a-b581-463e-bfab-e9b1c097444d":"简图编号","QueryScheme/query-scheme-1/5f608d9a-b581-463e-bfab-e9b1c097444d/placeHolder":"","QueryScheme/query-scheme-1/b315fa17-431e-45f1-9ee6-cc4f2dc93898":"简图名称","QueryScheme/query-scheme-1/b315fa17-431e-45f1-9ee6-cc4f2dc93898/placeHolder":"","QueryScheme/query-scheme-1/5894cd0b-fc61-413f-a4a3-8815e00c9d5c":"左侧直段长度","QueryScheme/query-scheme-1/5894cd0b-fc61-413f-a4a3-8815e00c9d5c/placeHolder":"","QueryScheme/query-scheme-1/b988dd2e-a318-4ba8-a259-896b6f903b1b":"右侧直段长度","QueryScheme/query-scheme-1/b988dd2e-a318-4ba8-a259-896b6f903b1b/placeHolder":"","QueryScheme/query-scheme-1/06967861-8580-45bc-9635-052f4e4351bf":"弯曲半径","QueryScheme/query-scheme-1/06967861-8580-45bc-9635-052f4e4351bf/placeHolder":"","QueryScheme/query-scheme-1/1afb7cb6-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/1afb7cb6-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/1afb7cb6-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/1afb7cb6-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/1afb7cb6-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/1afb7cb6-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/1afb7cb6-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/1afb7cb6-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/38877ecf-af5b-4441-af34-299ec48c3d62":"是否弃用(0:否，1: 是)","QueryScheme/query-scheme-1/38877ecf-af5b-4441-af34-299ec48c3d62/placeHolder":"","QueryScheme/query-scheme-1/501adf02-e03c-4392-a797-0f9b97849c4c":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/501adf02-e03c-4392-a797-0f9b97849c4c/placeHolder":"","QueryScheme/query-scheme-1/501adf02-e03c-4392-a797-0f9b97849c4c/control/enumValues/true":"true","QueryScheme/query-scheme-1/501adf02-e03c-4392-a797-0f9b97849c4c/control/enumValues/false":"false","QueryScheme/query-scheme-1/b10ea0f0-4fd6-49ff-a18a-f466a068f905":"附件Id","QueryScheme/query-scheme-1/b10ea0f0-4fd6-49ff-a18a-f466a068f905/placeHolder":"","QueryScheme/query-scheme-1/b10ea0f0-1497-4526-86f9-290aab400e0b":"附件名称","QueryScheme/query-scheme-1/b10ea0f0-1497-4526-86f9-290aab400e0b/placeHolder":"","QueryScheme/query-scheme-1/b10ea0f0-dd56-4cab-a54b-577a65f9eb6e":"附件大小","QueryScheme/query-scheme-1/b10ea0f0-dd56-4cab-a54b-577a65f9eb6e/placeHolder":"","QueryScheme/query-scheme-1/b10ea0f0-a1f5-4f6c-9c82-ddb10864c652":"附件上传时间","QueryScheme/query-scheme-1/b10ea0f0-a1f5-4f6c-9c82-ddb10864c652/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"弯管简图","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","modalcontainer_1469":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","mombendCode_5f608d9a_neyq":"简图编号","mombendName_b315fa17_3sev":"简图名称","momTemplateValue_8e3d248f_85iu":"模板取值","GridField/momTemplateValue_8e3d248f_85iu/enumData/1":"是","GridField/momTemplateValue_8e3d248f_85iu/enumData/0":"否","momImg_a1e0bc80_jqs8":"简图图片","modalcontainer_1469_dgmomglhqywgjtcard_momDrawFileUP_AttachmentId_f616d482_rgfv":"附件Id","modalcontainer_1469_dgmomglhqywgjtcard_TextBox/momDrawFileUP_AttachmentId_f616d482_rgfv/placeHolder":"","modalcontainer_1469_dgmomglhqywgjtcard_momDrawFileUP_FileName_f616d482_nvaj":"附件名称","modalcontainer_1469_dgmomglhqywgjtcard_TextBox/momDrawFileUP_FileName_f616d482_nvaj/placeHolder":"","modalcontainer_1469_dgmomglhqywgjtcard_momDrawFileUP_FileSize_f616d482_zlq7":"附件大小","modalcontainer_1469_dgmomglhqywgjtcard_NumberSpinner/momDrawFileUP_FileSize_f616d482_zlq7/placeHolder":"","modalcontainer_1469_dgmomglhqywgjtcard_momDrawFileUP_FileCreateTime_f616d482_e2m4":"附件上传时间","modalcontainer_1469_dgmomglhqywgjtcard_DateBox/momDrawFileUP_FileCreateTime_f616d482_e2m4/placeHolder":"","modalcontainer_1469_dgmomglhqywgjtcard_momLeftStrSecLength_802ce160_7cgl":"左侧直段长度","modalcontainer_1469_dgmomglhqywgjtcard_NumberSpinner/momLeftStrSecLength_802ce160_7cgl/placeHolder":"","modalcontainer_1469_dgmomglhqywgjtcard_momRightStrSecLength_7dbc2554_sn7e":"右侧直段长度","modalcontainer_1469_dgmomglhqywgjtcard_NumberSpinner/momRightStrSecLength_7dbc2554_sn7e/placeHolder":"","modalcontainer_1469_dgmomglhqywgjtcard_momBendingRadius_1b6f8d3a_hu7y":"弯曲半径","modalcontainer_1469_dgmomglhqywgjtcard_TextBox/momBendingRadius_1b6f8d3a_hu7y/placeHolder":"","modalcontainer_1469_dgmomglhqywgjtcard_root-component":"","modalcontainer_1469_dgmomglhqywgjtcard_root-layout":"","modalcontainer_1469_dgmomglhqywgjtcard_page-layout":"","modalcontainer_1469_dgmomglhqywgjtcard_page-container":"","modalcontainer_1469_dgmomglhqywgjtcard_page-header":"","modalcontainer_1469_dgmomglhqywgjtcard_header-nav":"","modalcontainer_1469_dgmomglhqywgjtcard_header-title-container":"","modalcontainer_1469_dgmomglhqywgjtcard_page-header-title":"","modalcontainer_1469_dgmomglhqywgjtcard_title":"弯管简图维护","modalcontainer_1469_dgmomglhqywgjtcard_page-header-toolbar":"","modalcontainer_1469_dgmomglhqywgjtcard_button-add":"新增","modalcontainer_1469_dgmomglhqywgjtcard_button-edit":"编辑","modalcontainer_1469_dgmomglhqywgjtcard_basic-form-component-ref":"","modalcontainer_1469_dgmomglhqywgjtcard_footer-buttons":"","modalcontainer_1469_dgmomglhqywgjtcard_button-save":"保存","modalcontainer_1469_dgmomglhqywgjtcard_button-cancel":"取消","modalcontainer_1469_dgmomglhqywgjtcard_basic-form-component":"","modalcontainer_1469_dgmomglhqywgjtcard_basic-form-section":"","modalcontainer_1469_dgmomglhqywgjtcard_Section/basic-form-section/mainTitle":"填报信息","modalcontainer_1469_dgmomglhqywgjtcard_Section/basic-form-section/subTitle":"","modalcontainer_1469_dgmomglhqywgjtcard_basic-form-layout":"","modalcontainer_1469_dgmomglhqywgjtcard_mombendCode_d847f02b_lvfp":"简图编号","modalcontainer_1469_dgmomglhqywgjtcard_TextBox/mombendCode_d847f02b_lvfp/placeHolder":"","modalcontainer_1469_dgmomglhqywgjtcard_mombendName_fc3e0b33_asok":"简图名称","modalcontainer_1469_dgmomglhqywgjtcard_TextBox/mombendName_fc3e0b33_asok/placeHolder":"","modalcontainer_1469_dgmomglhqywgjtcard_momTemplateValue_2d4bfc71_kknd":"模板取值","modalcontainer_1469_dgmomglhqywgjtcard_RadioGroup/momTemplateValue_2d4bfc71_kknd/1":"是","modalcontainer_1469_dgmomglhqywgjtcard_RadioGroup/momTemplateValue_2d4bfc71_kknd/0":"否","modalcontainer_1469_dgmomglhqywgjtcard_header-image":""}};

@Pipe({ name: 'lang' })
export class LangPipe implements PipeTransform {
  constructor(private translate: TranslateService, private http: HttpClient) { }
  transform(key: string, langCode: string, defaultValue?: string) {
      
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
  transform(key: string, langCode: string, defaultValue?: string) {
    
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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgjtwh-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglhqywgjt/" + langCode + ".json";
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
