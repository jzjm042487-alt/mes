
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjgcxgl-front/dgyjylinemanagementfromt/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"TextBox/momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m/placeHolder":"","button-add":"新增","button-edit":"编辑","momBy1_7b95f886_f4x2":"备用字段1","TextBox/momBy1_7b95f886_f4x2/placeHolder":"","momBy1_7b95f886_uj9z":"备用字段1","TextBox/momBy1_7b95f886_uj9z/placeHolder":"","momBy2_016f022e_gsh7":"备用字段2","TextBox/momBy2_016f022e_gsh7/placeHolder":"","TextBox/momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph/placeHolder":"","momXBK_MomXBK_MomReservoirAreaName_6284d758_jzf6":"线边库","LookupEdit/momXBK_MomXBK_MomReservoirAreaName_6284d758_jzf6/placeHolder":"","LookupEdit/momXBK_MomXBK_MomReservoirAreaName_6284d758_jzf6/dialogTitle":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"产线管理维护","page-header-toolbar":"","button-save":"保存","button-cancel":"取消","main-container":"","like-card-container":"","basic-form-component-ref":"","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momLineCode_6bd0d227_ihes":"产线编码","TextBox/momLineCode_6bd0d227_ihes/placeHolder":"","momLineName_51b34e7a_2afc":"产线名称","TextBox/momLineName_51b34e7a_2afc/placeHolder":"","momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m":"工作中心名称","LookupEdit/momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m/placeHolder":"","LookupEdit/momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m/dialogTitle":"","momProductionType_ac9bd51a_wah9":"生产类型","EnumField/momProductionType_ac9bd51a_wah9/placeHolder":"","EnumField/momProductionType_ac9bd51a_wah9/enumData/0":"连续生产","EnumField/momProductionType_ac9bd51a_wah9/enumData/1":"不连续生产","momLineMethod_8a1b0be4_srxe":"产线方式","EnumField/momLineMethod_8a1b0be4_srxe/placeHolder":"","EnumField/momLineMethod_8a1b0be4_srxe/enumData/0":"手动","EnumField/momLineMethod_8a1b0be4_srxe/enumData/1":"自动","momLineType_da218704_bniv":"产线类型","EnumField/momLineType_da218704_bniv/placeHolder":"","EnumField/momLineType_da218704_bniv/enumData/1":"备料设备","EnumField/momLineType_da218704_bniv/enumData/2":"对接焊设备","EnumField/momLineType_da218704_bniv/enumData/3":"弯管设备","EnumField/momLineType_da218704_bniv/enumData/4":"装配设备","momFeature_7d19d85e_0ib6":"产线特征信息","EnumField/momFeature_7d19d85e_0ib6/placeHolder":"","EnumField/momFeature_7d19d85e_0ib6/enumData/0":"没有特殊处理","EnumField/momFeature_7d19d85e_0ib6/enumData/1":"代表在0.5-1M 时先切第一段","EnumField/momFeature_7d19d85e_0ib6/enumData/2":"代表切完后再完全其他工序","momProductionlinebpan_cb09f20b_kvbp":"产线所属跨","EnumField/momProductionlinebpan_cb09f20b_kvbp/placeHolder":"","EnumField/momProductionlinebpan_cb09f20b_kvbp/enumData/0":"5跨","EnumField/momProductionlinebpan_cb09f20b_kvbp/enumData/1":"7跨","momIsSawing_20fd8fc7_uq8k":"可同时锯切两根","EnumField/momIsSawing_20fd8fc7_uq8k/placeHolder":"","EnumField/momIsSawing_20fd8fc7_uq8k/enumData/0":"是","EnumField/momIsSawing_20fd8fc7_uq8k/enumData/1":"否","momSawingOnelength_0d4d880b_lg0c":"是否锯切第一段可允许长度在0.5-1m","EnumField/momSawingOnelength_0d4d880b_lg0c/placeHolder":"","EnumField/momSawingOnelength_0d4d880b_lg0c/enumData/0":"是","EnumField/momSawingOnelength_0d4d880b_lg0c/enumData/1":"否","momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph":"库区名称","LookupEdit/momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph/placeHolder":"","LookupEdit/momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph/dialogTitle":"","workshopCode_d271f54f_x8a2":"车间编码","EnumField/workshopCode_d271f54f_x8a2/placeHolder":"","EnumField/workshopCode_d271f54f_x8a2/enumData/0":"A102","EnumField/workshopCode_d271f54f_x8a2/enumData/1":"A102_2"}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjgcxgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgyjylinemanagementfromt/" + langCode + ".json";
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
