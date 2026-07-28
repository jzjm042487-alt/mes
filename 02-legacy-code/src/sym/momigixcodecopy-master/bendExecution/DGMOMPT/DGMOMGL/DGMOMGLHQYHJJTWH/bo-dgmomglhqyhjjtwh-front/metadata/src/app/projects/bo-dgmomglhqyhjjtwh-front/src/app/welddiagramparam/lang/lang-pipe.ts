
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhjjtwh-front/welddiagramparam/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momFlatSteelPos1_9ccb64f7_06zk":"扁钢位置1","momFlatSteelPos2_5256bf04_ujck":"扁钢位置2","QueryScheme/query-scheme-1/9ccb64f7-651e-44c4-af98-860ac650650b":"扁钢位置1","QueryScheme/query-scheme-1/9ccb64f7-651e-44c4-af98-860ac650650b/placeHolder":"","QueryScheme/query-scheme-1/5256bf04-e64d-4f97-acd1-779e3e81b94e":"扁钢位置2","QueryScheme/query-scheme-1/5256bf04-e64d-4f97-acd1-779e3e81b94e/placeHolder":"","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/766d2f60-5340-4e12-b794-2c8d2b179f3f":"主键","QueryScheme/query-scheme-1/766d2f60-5340-4e12-b794-2c8d2b179f3f/placeHolder":"","QueryScheme/query-scheme-1/6908a551-8771-4fec-85a7-f596deda64cd":"版本","QueryScheme/query-scheme-1/6908a551-8771-4fec-85a7-f596deda64cd/placeHolder":"","QueryScheme/query-scheme-1/0c93eb42-88e2-45d2-965e-c652fe502451":"简图编号","QueryScheme/query-scheme-1/0c93eb42-88e2-45d2-965e-c652fe502451/placeHolder":"","QueryScheme/query-scheme-1/5b46f853-d6aa-40e7-b390-e679437439dc":"管子长度","QueryScheme/query-scheme-1/5b46f853-d6aa-40e7-b390-e679437439dc/placeHolder":"","QueryScheme/query-scheme-1/b2706e88-f916-4b8e-b4c9-339290e3bfef":"气割形式","QueryScheme/query-scheme-1/b2706e88-f916-4b8e-b4c9-339290e3bfef/placeHolder":"","QueryScheme/query-scheme-1/9967ae3f-da73-4de9-b192-46e5af74be8e":"焊接位置1","QueryScheme/query-scheme-1/9967ae3f-da73-4de9-b192-46e5af74be8e/placeHolder":"","QueryScheme/query-scheme-1/1e73ae63-5183-49b0-862e-945f6cc39c96":"节距","QueryScheme/query-scheme-1/1e73ae63-5183-49b0-862e-945f6cc39c96/placeHolder":"","QueryScheme/query-scheme-1/d16337fe-aaa5-4ad4-b099-640199302c37":"斜率","QueryScheme/query-scheme-1/d16337fe-aaa5-4ad4-b099-640199302c37/placeHolder":"","QueryScheme/query-scheme-1/2857a692-0b6f-43cb-b66a-ab94effef774":"数据新增和更新的人和时间","QueryScheme/query-scheme-1/2857a692-0b6f-43cb-b66a-ab94effef774/placeHolder":"","QueryScheme/query-scheme-1/d4a4422f-7a54-4552-8c6e-8cb60fa904be":"是否弃用(0:否，1: 是)","QueryScheme/query-scheme-1/d4a4422f-7a54-4552-8c6e-8cb60fa904be/placeHolder":"","QueryScheme/query-scheme-1/d4a4422f-7a54-4552-8c6e-8cb60fa904be/control/enumValues/true":"true","QueryScheme/query-scheme-1/d4a4422f-7a54-4552-8c6e-8cb60fa904be/control/enumValues/false":"false","QueryScheme/query-scheme-1/35350b32-4a6a-4616-ae91-6d9a217dac98":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/35350b32-4a6a-4616-ae91-6d9a217dac98/placeHolder":"","QueryScheme/query-scheme-1/35350b32-4a6a-4616-ae91-6d9a217dac98/control/enumValues/true":"true","QueryScheme/query-scheme-1/35350b32-4a6a-4616-ae91-6d9a217dac98/control/enumValues/false":"false","QueryScheme/query-scheme-1/b091f18d-48dd-4fc6-9fd8-0bf62f4cf9d6":"焊接位置2","QueryScheme/query-scheme-1/b091f18d-48dd-4fc6-9fd8-0bf62f4cf9d6/placeHolder":"","QueryScheme/query-scheme-1/d95e1790-f555-4d17-a081-d2706759ce67":"扁钢方位","QueryScheme/query-scheme-1/d95e1790-f555-4d17-a081-d2706759ce67/placeHolder":"","QueryScheme/query-scheme-1/d95e1790-f555-4d17-a081-d2706759ce67/control/enumValues/SX":"上下","QueryScheme/query-scheme-1/d95e1790-f555-4d17-a081-d2706759ce67/control/enumValues/ZY":"左右","QueryScheme/query-scheme-1/d95e1790-f555-4d17-a081-d2706759ce67/control/enumValues/XS":"下上","QueryScheme/query-scheme-1/d95e1790-f555-4d17-a081-d2706759ce67/control/enumValues/YZ":"右左","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"焊接简图参数","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","modalcontainer_0668":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momDiagram_0c93eb42_nkqn":"简图编号","momPipelength_5b46f853_s7iz":"管子长度","momFlatSteelOrientation_d95e1790_rmym":"扁钢方位","GridField/momFlatSteelOrientation_d95e1790_rmym/enumData/SX":"上下","GridField/momFlatSteelOrientation_d95e1790_rmym/enumData/ZY":"左右","GridField/momFlatSteelOrientation_d95e1790_rmym/enumData/XS":"下上","GridField/momFlatSteelOrientation_d95e1790_rmym/enumData/YZ":"右左","momFlatSteelPost1_1004c533_qakb":"扁钢位置1","momFlatSteelPost2_bcd83149_gg5q":"扁钢位置2","momWeldPos1_9967ae3f_pw8w":"焊接位置1","momWeldPos2_b091f18d_rz7o":"焊接位置2","momGasCutting_b2706e88_hi5q":"气割形式","momPitch_1e73ae63_wq94":"节距","momSlope_d16337fe_cq0x":"斜率","momISendVal_0e759f4a_isb9":"是否传值","GridField/momISendVal_0e759f4a_isb9/formatter/trueText":"是","GridField/momISendVal_0e759f4a_isb9/formatter/falseText":"否","momDrawNoView_1499efae_pw9q":"简图id","modalcontainer_0668_welddiagramparamwh_NumberSpinner/momFlatSteelPos1_434d3334_lidj/placeHolder":"","modalcontainer_0668_welddiagramparamwh_NumberSpinner/momFlatSteelPos2_0638f703_x45s/placeHolder":"","modalcontainer_0668_welddiagramparamwh_momFlatSteelPos1_434d3334_lidj":"扁钢位置1","modalcontainer_0668_welddiagramparamwh_TextBox/momFlatSteelPos1_434d3334_lidj/placeHolder":"","modalcontainer_0668_welddiagramparamwh_momFlatSteelPos2_0638f703_x45s":"扁钢位置2","modalcontainer_0668_welddiagramparamwh_TextBox/momFlatSteelPos2_0638f703_x45s/placeHolder":"","modalcontainer_0668_welddiagramparamwh_TextBox/momSelDraw_adea3ba6_029f/placeHolder":"","modalcontainer_0668_welddiagramparamwh_momDrawType_eec17806_oo4p":"简图类型","modalcontainer_0668_welddiagramparamwh_EnumField/momDrawType_eec17806_oo4p/placeHolder":"","modalcontainer_0668_welddiagramparamwh_EnumField/momDrawType_eec17806_oo4p/enumData/0":"矩形简图","modalcontainer_0668_welddiagramparamwh_EnumField/momDrawType_eec17806_oo4p/enumData/1":"斜率简图","modalcontainer_0668_welddiagramparamwh_EnumField/momDrawType_eec17806_oo4p/enumData/2":"简图3","modalcontainer_0668_welddiagramparamwh_momBgImage_b09ce011_h8xj":"背景图","modalcontainer_0668_welddiagramparamwh_TextBox/momBgImage_b09ce011_h8xj/placeHolder":"","modalcontainer_0668_welddiagramparamwh_momISEnteringGinseng_8701174a_dkvj":"是否入参","modalcontainer_0668_welddiagramparamwh_RadioGroup/momISEnteringGinseng_8701174a_dkvj/0":"是","modalcontainer_0668_welddiagramparamwh_RadioGroup/momISEnteringGinseng_8701174a_dkvj/1":"否","modalcontainer_0668_welddiagramparamwh_LookupEdit/momDrawNoView_dadc9709_v4up/placeHolder":"","modalcontainer_0668_welddiagramparamwh_LookupEdit/momDrawNoView_dadc9709_v4up/dialogTitle":"","modalcontainer_0668_welddiagramparamwh_root-component":"","modalcontainer_0668_welddiagramparamwh_root-layout":"","modalcontainer_0668_welddiagramparamwh_page-layout":"","modalcontainer_0668_welddiagramparamwh_page-container":"","modalcontainer_0668_welddiagramparamwh_page-header":"","modalcontainer_0668_welddiagramparamwh_header-nav":"","modalcontainer_0668_welddiagramparamwh_header-title-container":"","modalcontainer_0668_welddiagramparamwh_page-header-title":"","modalcontainer_0668_welddiagramparamwh_title":"焊接简图参数维护","modalcontainer_0668_welddiagramparamwh_page-header-toolbar":"","modalcontainer_0668_welddiagramparamwh_button-add":"新增","modalcontainer_0668_welddiagramparamwh_button-edit":"编辑","modalcontainer_0668_welddiagramparamwh_toolBarItem-obke":"赋值null勿删","modalcontainer_0668_welddiagramparamwh_basic-form-component-ref":"","modalcontainer_0668_welddiagramparamwh_htmltemplate_0254":"","modalcontainer_0668_welddiagramparamwh_footer-buttons":"","modalcontainer_0668_welddiagramparamwh_button-save":"保存","modalcontainer_0668_welddiagramparamwh_button-cancel":"取消","modalcontainer_0668_welddiagramparamwh_basic-form-component":"","modalcontainer_0668_welddiagramparamwh_basic-form-section":"","modalcontainer_0668_welddiagramparamwh_Section/basic-form-section/mainTitle":"","modalcontainer_0668_welddiagramparamwh_Section/basic-form-section/subTitle":"","modalcontainer_0668_welddiagramparamwh_basic-form-layout":"","modalcontainer_0668_welddiagramparamwh_momDiagram_a8b3ba0a_sepq":"简图编号","modalcontainer_0668_welddiagramparamwh_TextBox/momDiagram_a8b3ba0a_sepq/placeHolder":"","modalcontainer_0668_welddiagramparamwh_momPipelength_24cd1dc8_q5wt":"管子长度","modalcontainer_0668_welddiagramparamwh_NumberSpinner/momPipelength_24cd1dc8_q5wt/placeHolder":"","modalcontainer_0668_welddiagramparamwh_momSlope_f5a324e5_t11f":"斜率","modalcontainer_0668_welddiagramparamwh_NumberSpinner/momSlope_f5a324e5_t11f/placeHolder":"","modalcontainer_0668_welddiagramparamwh_momPitch_877ab412_0zrc":"节距","modalcontainer_0668_welddiagramparamwh_NumberSpinner/momPitch_877ab412_0zrc/placeHolder":"","modalcontainer_0668_welddiagramparamwh_momGasCutting_04c15fd4_sdjf":"气割形式","modalcontainer_0668_welddiagramparamwh_TextBox/momGasCutting_04c15fd4_sdjf/placeHolder":"","modalcontainer_0668_welddiagramparamwh_momFlatSteelOrientation_fe922713_dfwh":"扁钢方位","modalcontainer_0668_welddiagramparamwh_EnumField/momFlatSteelOrientation_fe922713_dfwh/placeHolder":"","modalcontainer_0668_welddiagramparamwh_EnumField/momFlatSteelOrientation_fe922713_dfwh/enumData/SX":"上下","modalcontainer_0668_welddiagramparamwh_EnumField/momFlatSteelOrientation_fe922713_dfwh/enumData/ZY":"左右","modalcontainer_0668_welddiagramparamwh_EnumField/momFlatSteelOrientation_fe922713_dfwh/enumData/XS":"下上","modalcontainer_0668_welddiagramparamwh_EnumField/momFlatSteelOrientation_fe922713_dfwh/enumData/YZ":"右左","modalcontainer_0668_welddiagramparamwh_momFlatSteelPost1_4319840b_4wez":"扁钢位置1","modalcontainer_0668_welddiagramparamwh_NumberSpinner/momFlatSteelPost1_4319840b_4wez/placeHolder":"","modalcontainer_0668_welddiagramparamwh_momFlatSteelPost2_bf261fb0_s3t0":"扁钢位置2","modalcontainer_0668_welddiagramparamwh_NumberSpinner/momFlatSteelPost2_bf261fb0_s3t0/placeHolder":"","modalcontainer_0668_welddiagramparamwh_momWeldPos1_d154005e_vws7":"焊接位置1","modalcontainer_0668_welddiagramparamwh_NumberSpinner/momWeldPos1_d154005e_vws7/placeHolder":"","modalcontainer_0668_welddiagramparamwh_momWeldPos2_54aecb8e_q4tq":"焊接位置2","modalcontainer_0668_welddiagramparamwh_NumberSpinner/momWeldPos2_54aecb8e_q4tq/placeHolder":"","modalcontainer_0668_welddiagramparamwh_momSelDraw_adea3ba6_029f":"选择简图","modalcontainer_0668_welddiagramparamwh_LookupEdit/momSelDraw_adea3ba6_029f/placeHolder":"","modalcontainer_0668_welddiagramparamwh_LookupEdit/momSelDraw_adea3ba6_029f/dialogTitle":"","modalcontainer_0668_welddiagramparamwh_momISendVal_6ee7dd88_6g3h":"是否传值","modalcontainer_0668_welddiagramparamwh_momDrawNoView_dadc9709_v4up":"简图id","modalcontainer_0668_welddiagramparamwh_TextBox/momDrawNoView_dadc9709_v4up/placeHolder":""}};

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
          const versionKey = "welddiagramparam/" + langCode + ".json";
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
