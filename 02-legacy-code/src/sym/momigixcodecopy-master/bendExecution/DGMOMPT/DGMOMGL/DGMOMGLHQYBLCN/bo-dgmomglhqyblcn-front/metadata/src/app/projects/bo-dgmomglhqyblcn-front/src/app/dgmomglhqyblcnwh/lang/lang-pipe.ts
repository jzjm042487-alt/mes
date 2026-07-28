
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyblcn-front/dgmomglhqyblcnwh/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"toolBarItem-97oi":"按钮","momCapacity_46250d77_8vj0":"备料线能力（根）","GridField/momCapacity_46250d77_8vj0/editor/momCapacity_46250d77_np1j":"备料线能力（根）","GridField/momCapacity_46250d77_8vj0/editor/NumberSpinner/momCapacity_46250d77_np1j/placeHolder":"","GridField/momMaterial_27af1f12_i3p1/enumData/0":"SA-213TP310HCbN","GridField/momMaterial_27af1f12_i3p1/enumData/1":"SA-213TP347H","GridField/momMaterial_27af1f12_i3p1/enumData/2":"SA-213S30432","GridField/momMaterial_27af1f12_i3p1/enumData/3":"SA-213TP304HFG","GridField/momMaterial_27af1f12_i3p1/enumData/4":"SA-213T91","GridField/momMaterial_27af1f12_i3p1/enumData/5":"SA-213T92","GridField/momMaterial_27af1f12_i3p1/enumData/6":"12Cr1MoVG","toolBarItem-f1g4":"按钮","momMaterial_27af1f12_i3p1":"材质已弃用)","GridField/momMaterial_27af1f12_i3p1/enumData/SA-213TP310HCbN":"SA-213TP310HCbN","GridField/momMaterial_27af1f12_i3p1/enumData/SA-213TP347H":"SA-213TP347H","GridField/momMaterial_27af1f12_i3p1/enumData/SA-213S30432":"SA-213S30432","GridField/momMaterial_27af1f12_i3p1/enumData/SA-213TP304HFG":"SA-213TP304HFG","GridField/momMaterial_27af1f12_i3p1/enumData/SA-213T91":"SA-213T91","GridField/momMaterial_27af1f12_i3p1/enumData/SA-213T92":"SA-213T92","GridField/momMaterial_27af1f12_i3p1/enumData/12Cr1MoVG":"12Cr1MoVG","GridField/momMaterial_27af1f12_i3p1/enumData/SA-213T91type1":"SA-213T91type1","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"备料产能维护","page-header-toolbar":"","button-add":"新增","toolBarItem-gcg8":"单条编辑","button-edit":"批量编辑","button-delete":"删除","button-save":"保存","button-cancel":"取消","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momLineType_0b87013c_94to":"线别","GridField/momLineType_0b87013c_94to/enumData/0":"自动线","GridField/momLineType_0b87013c_94to/enumData/1":"手工线","momProcessingType_33e13c6a_q8vr":"加工类别","GridField/momProcessingType_33e13c6a_q8vr/enumData/0":"切管","GridField/momProcessingType_33e13c6a_q8vr/enumData/1":"倒角","GridField/momProcessingType_33e13c6a_q8vr/enumData/2":"磨光","momMaterialnew_MomMaterialnew_MomMaterialQuality_bcb5c294_6gd8":"材质","GridField/momMaterialnew_MomMaterialnew_MomMaterialQuality_bcb5c294_6gd8/editor/momMaterialnew_MomMaterialnew_MomMaterialQuality_bcb5c294_248r":"材质","GridField/momMaterialnew_MomMaterialnew_MomMaterialQuality_bcb5c294_6gd8/editor/LookupEdit/momMaterialnew_MomMaterialnew_MomMaterialQuality_bcb5c294_248r/placeHolder":"","GridField/momMaterialnew_MomMaterialnew_MomMaterialQuality_bcb5c294_6gd8/editor/LookupEdit/momMaterialnew_MomMaterialnew_MomMaterialQuality_bcb5c294_248r/dialogTitle":"","momLowerLimitWallThickness_87be7a7e_4qdt":"壁厚下限值","GridField/momLowerLimitWallThickness_87be7a7e_4qdt/editor/momLowerLimitWallThickness_87be7a7e_jpsd":"壁厚下限值","GridField/momLowerLimitWallThickness_87be7a7e_4qdt/editor/NumberSpinner/momLowerLimitWallThickness_87be7a7e_jpsd/placeHolder":"","momLowerLimitOperator_1b6a7cd6_g6u2":"下限值比较符","GridField/momLowerLimitOperator_1b6a7cd6_g6u2/enumData/0":">","GridField/momLowerLimitOperator_1b6a7cd6_g6u2/enumData/1":"≥","momUpperLimitWallThickness_1849725d_y49v":"壁厚上限值","GridField/momUpperLimitWallThickness_1849725d_y49v/editor/momUpperLimitWallThickness_1849725d_7t4e":"壁厚上限值","GridField/momUpperLimitWallThickness_1849725d_y49v/editor/NumberSpinner/momUpperLimitWallThickness_1849725d_7t4e/placeHolder":"","momUpperLimitOperator_24a3ace4_gse5":"上限值比较符","GridField/momUpperLimitOperator_24a3ace4_gse5/enumData/0":"<","GridField/momUpperLimitOperator_24a3ace4_gse5/enumData/1":"≤","momCapacity_46250d77_a860":"备料线能力（根）","GridField/momCapacity_46250d77_a860/editor/momCapacity_46250d77_1pj5":"备料线能力（根）","GridField/momCapacity_46250d77_a860/editor/NumberSpinner/momCapacity_46250d77_1pj5/placeHolder":"","momSingleProcessingTime_8811226b_8vzk":"单根加工时间（s）","GridField/momSingleProcessingTime_8811226b_8vzk/editor/momSingleProcessingTime_8811226b_zf0l":"单根加工时间（s）","GridField/momSingleProcessingTime_8811226b_8vzk/editor/NumberSpinner/momSingleProcessingTime_8811226b_zf0l/placeHolder":""}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyblcn-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglhqyblcnwh/" + langCode + ".json";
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
