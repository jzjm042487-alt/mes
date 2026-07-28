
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgzx-front/zzpconfigcard/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"TextBox/momPartCategory_MomPartCategory_MomPartType_05a6fca7_7nnx/placeHolder":"","TextBox/momStandardProcessId_MomStandardProcessId_MomProcessCode_d4a1053c_yod9/placeHolder":"","TextBox/momFactoryId_MomFactoryId_MomFactoryName_99d1f3db_hubp/placeHolder":"","TextBox/momQualityInspectionFormId_MomQualityInspectionForm_name_9ef41613_fqge/placeHolder":"","TextBox/momComponentCategory_MomComponentCategory_MomComponentTypeName_fc85ba10_5ey8/placeHolder":"","root-component":"","root-layout":"","page-layout":"","page-container":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"在制品工序配置维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","basic-form-component-ref":"","footer-buttons":"","button-save":"保存","button-cancel":"取消","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"填报信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momComponentCategory_MomComponentCategory_MomComponentTypeName_fc85ba10_5ey8":"零件类别","LookupEdit/momComponentCategory_MomComponentCategory_MomComponentTypeName_fc85ba10_5ey8/placeHolder":"","LookupEdit/momComponentCategory_MomComponentCategory_MomComponentTypeName_fc85ba10_5ey8/dialogTitle":"","momPartCategory_MomPartCategory_MomPartType_05a6fca7_7nnx":"部件类型","LookupEdit/momPartCategory_MomPartCategory_MomPartType_05a6fca7_7nnx/placeHolder":"","LookupEdit/momPartCategory_MomPartCategory_MomPartType_05a6fca7_7nnx/dialogTitle":"","momProcessType_a5b13326_fyuv":"工序类型","EnumField/momProcessType_a5b13326_fyuv/placeHolder":"","EnumField/momProcessType_a5b13326_fyuv/enumData/0":"热处理","EnumField/momProcessType_a5b13326_fyuv/enumData/1":"油漆","EnumField/momProcessType_a5b13326_fyuv/enumData/2":"水压","EnumField/momProcessType_a5b13326_fyuv/enumData/3":"气割","EnumField/momProcessType_a5b13326_fyuv/enumData/4":"加工坡口","EnumField/momProcessType_a5b13326_fyuv/enumData/5":"发运","EnumField/momProcessType_a5b13326_fyuv/enumData/6":"包装","momZZPForm_48f896ed_9xmq":"在制品形式","EnumField/momZZPForm_48f896ed_9xmq/placeHolder":"","EnumField/momZZPForm_48f896ed_9xmq/enumData/0":"机焊后管圈","EnumField/momZZPForm_48f896ed_9xmq/enumData/1":"弯管后管圈","EnumField/momZZPForm_48f896ed_9xmq/enumData/2":"装配管屏","EnumField/momZZPForm_48f896ed_9xmq/enumData/3":"热处理管屏","EnumField/momZZPForm_48f896ed_9xmq/enumData/4":"水压管屏","EnumField/momZZPForm_48f896ed_9xmq/enumData/5":"油包管屏","EnumField/momZZPForm_48f896ed_9xmq/enumData/6":"备料管段","EnumField/momZZPForm_48f896ed_9xmq/enumData/7":"共用段管圈","EnumField/momZZPForm_48f896ed_9xmq/enumData/8":"共用弯管","EnumField/momZZPForm_48f896ed_9xmq/enumData/9":"包装后管屏","momStandardProcessId_MomStandardProcessId_MomProcessCode_d4a1053c_yod9":"工序编码","LookupEdit/momStandardProcessId_MomStandardProcessId_MomProcessCode_d4a1053c_yod9/placeHolder":"","LookupEdit/momStandardProcessId_MomStandardProcessId_MomProcessCode_d4a1053c_yod9/dialogTitle":"","momStandardProcessId_MomStandardProcessId_MomProcessName_1d8f36fd_kyie":"工序名称","TextBox/momStandardProcessId_MomStandardProcessId_MomProcessName_1d8f36fd_kyie/placeHolder":"","momFactoryId_MomFactoryId_MomFactoryName_99d1f3db_hubp":"工厂名称","LookupEdit/momFactoryId_MomFactoryId_MomFactoryName_99d1f3db_hubp/placeHolder":"","LookupEdit/momFactoryId_MomFactoryId_MomFactoryName_99d1f3db_hubp/dialogTitle":"","momQualityInspectionFormId_MomQualityInspectionForm_name_9ef41613_fqge":"模板名称","LookupEdit/momQualityInspectionFormId_MomQualityInspectionForm_name_9ef41613_fqge/placeHolder":"","LookupEdit/momQualityInspectionFormId_MomQualityInspectionForm_name_9ef41613_fqge/dialogTitle":""}};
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
          const versionKey = "zzpconfigcard/" + langCode + ".json";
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
