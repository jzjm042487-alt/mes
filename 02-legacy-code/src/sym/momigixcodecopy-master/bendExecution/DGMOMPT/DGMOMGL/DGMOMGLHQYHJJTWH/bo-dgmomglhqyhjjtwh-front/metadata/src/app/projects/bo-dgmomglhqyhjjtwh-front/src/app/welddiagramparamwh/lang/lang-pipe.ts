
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhjjtwh-front/welddiagramparamwh/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"NumberSpinner/momFlatSteelPos1_434d3334_lidj/placeHolder":"","NumberSpinner/momFlatSteelPos2_0638f703_x45s/placeHolder":"","momFlatSteelPos1_434d3334_lidj":"扁钢位置1","TextBox/momFlatSteelPos1_434d3334_lidj/placeHolder":"","momFlatSteelPos2_0638f703_x45s":"扁钢位置2","TextBox/momFlatSteelPos2_0638f703_x45s/placeHolder":"","TextBox/momSelDraw_adea3ba6_029f/placeHolder":"","momDrawType_eec17806_oo4p":"简图类型","EnumField/momDrawType_eec17806_oo4p/placeHolder":"","EnumField/momDrawType_eec17806_oo4p/enumData/0":"矩形简图","EnumField/momDrawType_eec17806_oo4p/enumData/1":"斜率简图","EnumField/momDrawType_eec17806_oo4p/enumData/2":"简图3","momBgImage_b09ce011_h8xj":"背景图","TextBox/momBgImage_b09ce011_h8xj/placeHolder":"","momISEnteringGinseng_8701174a_dkvj":"是否入参","RadioGroup/momISEnteringGinseng_8701174a_dkvj/0":"是","RadioGroup/momISEnteringGinseng_8701174a_dkvj/1":"否","LookupEdit/momDrawNoView_dadc9709_v4up/placeHolder":"","LookupEdit/momDrawNoView_dadc9709_v4up/dialogTitle":"","root-component":"","root-layout":"","page-layout":"","page-container":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"焊接简图参数维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","toolBarItem-obke":"赋值null勿删","basic-form-component-ref":"","htmltemplate_0254":"","footer-buttons":"","button-save":"保存","button-cancel":"取消","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"","Section/basic-form-section/subTitle":"","basic-form-layout":"","momDiagram_a8b3ba0a_sepq":"简图编号","TextBox/momDiagram_a8b3ba0a_sepq/placeHolder":"","momPipelength_24cd1dc8_q5wt":"管子长度","NumberSpinner/momPipelength_24cd1dc8_q5wt/placeHolder":"","momSlope_f5a324e5_t11f":"斜率","NumberSpinner/momSlope_f5a324e5_t11f/placeHolder":"","momPitch_877ab412_0zrc":"节距","NumberSpinner/momPitch_877ab412_0zrc/placeHolder":"","momGasCutting_04c15fd4_sdjf":"气割形式","TextBox/momGasCutting_04c15fd4_sdjf/placeHolder":"","momFlatSteelOrientation_fe922713_dfwh":"扁钢方位","EnumField/momFlatSteelOrientation_fe922713_dfwh/placeHolder":"","EnumField/momFlatSteelOrientation_fe922713_dfwh/enumData/SX":"上下","EnumField/momFlatSteelOrientation_fe922713_dfwh/enumData/ZY":"左右","EnumField/momFlatSteelOrientation_fe922713_dfwh/enumData/XS":"下上","EnumField/momFlatSteelOrientation_fe922713_dfwh/enumData/YZ":"右左","momFlatSteelPost1_4319840b_4wez":"扁钢位置1","NumberSpinner/momFlatSteelPost1_4319840b_4wez/placeHolder":"","momFlatSteelPost2_bf261fb0_s3t0":"扁钢位置2","NumberSpinner/momFlatSteelPost2_bf261fb0_s3t0/placeHolder":"","momWeldPos1_d154005e_vws7":"焊接位置1","NumberSpinner/momWeldPos1_d154005e_vws7/placeHolder":"","momWeldPos2_54aecb8e_q4tq":"焊接位置2","NumberSpinner/momWeldPos2_54aecb8e_q4tq/placeHolder":"","momSelDraw_adea3ba6_029f":"选择简图","LookupEdit/momSelDraw_adea3ba6_029f/placeHolder":"","LookupEdit/momSelDraw_adea3ba6_029f/dialogTitle":"","momISendVal_6ee7dd88_6g3h":"是否传值","momDrawNoView_dadc9709_v4up":"简图id","TextBox/momDrawNoView_dadc9709_v4up/placeHolder":""}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhjjtwh-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "welddiagramparamwh/" + langCode + ".json";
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
