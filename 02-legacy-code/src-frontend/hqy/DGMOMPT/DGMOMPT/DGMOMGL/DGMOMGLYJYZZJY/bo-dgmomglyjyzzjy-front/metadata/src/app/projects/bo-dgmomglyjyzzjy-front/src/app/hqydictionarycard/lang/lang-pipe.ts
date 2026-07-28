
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjy-front/hqydictionarycard/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"字典管理维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","dgmomglhqyzdsj-tab-page":"字典数据","dgmomglhqyzdsj-component-ref":"","dgmomglhqyzdsj-tab-toolbar":"","dgmomglhqyzdsjAddButton":"新增","dgmomglhqyzdsjRemoveButton":"删除","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","dictionaryNumber_67e7a6b5_hysr":"字典编号","TextBox/dictionaryNumber_67e7a6b5_hysr/placeHolder":"","dictionaryName_220c5fe1_ha5j":"字典名称","TextBox/dictionaryName_220c5fe1_ha5j/placeHolder":"","dictionaryType_e112e81c_y485":"字典类型","TextBox/dictionaryType_e112e81c_y485/placeHolder":"","dictionaryRemark_377d3b17_g36m":"备注","TextBox/dictionaryRemark_377d3b17_g36m/placeHolder":"","dictionaryStatus_2a3e6372_10cw":"字典状态","EnumField/dictionaryStatus_2a3e6372_10cw/placeHolder":"","EnumField/dictionaryStatus_2a3e6372_10cw/enumData/0":"启用","EnumField/dictionaryStatus_2a3e6372_10cw/enumData/1":"停用","dgmomglhqyzdsj-component":"","dgmomglhqyzdsj-component-layout":"","dataGrid_dgmomglhqyzdsj":"","DataGrid/dataGrid_dgmomglhqyzdsj/lineNumberTitle":"","DataGrid/dataGrid_dgmomglhqyzdsj/OperateEditButton":"编辑","DataGrid/dataGrid_dgmomglhqyzdsj/OperateDeleteButton":"删除","DataGrid/dataGrid_dgmomglhqyzdsj/OperateColumn":"操作","dictionaryCode_7cc6d833_h99k":"字典编码","GridField/dictionaryCode_7cc6d833_h99k/editor/dictionaryCode_7cc6d833_u7ca":"字典编码","GridField/dictionaryCode_7cc6d833_h99k/editor/TextBox/dictionaryCode_7cc6d833_u7ca/placeHolder":"","dictionaryTip_df09d429_zxiq":"字典标签","GridField/dictionaryTip_df09d429_zxiq/editor/dictionaryTip_df09d429_h3fj":"字典标签","GridField/dictionaryTip_df09d429_zxiq/editor/TextBox/dictionaryTip_df09d429_h3fj/placeHolder":"","dictionaryKey_83a55aae_8f3w":"字典键值","GridField/dictionaryKey_83a55aae_8f3w/editor/dictionaryKey_83a55aae_wjde":"字典键值","GridField/dictionaryKey_83a55aae_8f3w/editor/TextBox/dictionaryKey_83a55aae_wjde/placeHolder":"","dictionarySort_64f10594_yvcj":"字典排序","GridField/dictionarySort_64f10594_yvcj/editor/dictionarySort_64f10594_ib9p":"字典排序","GridField/dictionarySort_64f10594_yvcj/editor/TextBox/dictionarySort_64f10594_ib9p/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjy-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "hqydictionarycard/" + langCode + ".json";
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
