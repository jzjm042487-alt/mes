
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgzx-front/dgmomglsymckzkrwlist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momDataState_803300c8_3qe5":"数据状态(0:有效，1:无效)","GridField/momDataState_803300c8_3qe5/editor/momDataState_803300c8_6u86":"数据状态(0:有效，1:无效)","GridField/momDataState_803300c8_3qe5/formatter/trueText":"是","GridField/momDataState_803300c8_3qe5/formatter/falseText":"否","root-component":"","root-layout":"","query-scheme-container-6joe":"","Section/query-scheme-container-6joe/mainTitle":"","Section/query-scheme-container-6joe/subTitle":"","query-scheme-6joe":"默认筛选方案","QueryScheme/query-scheme-6joe/9c3953b2-64a2-452d-9a31-acc7e4ff22f2":"任务状态，0:未完成,1:完成","QueryScheme/query-scheme-6joe/9c3953b2-64a2-452d-9a31-acc7e4ff22f2/placeHolder":"","QueryScheme/query-scheme-6joe/9c3953b2-64a2-452d-9a31-acc7e4ff22f2/control/enumValues/0":"未完成","QueryScheme/query-scheme-6joe/9c3953b2-64a2-452d-9a31-acc7e4ff22f2/control/enumValues/1":"完成","QueryScheme/query-scheme-6joe/37919d12-508c-4cf6-b9fb-f73d09cccb97":"工号","QueryScheme/query-scheme-6joe/37919d12-508c-4cf6-b9fb-f73d09cccb97/placeHolder":"","QueryScheme/query-scheme-6joe/ca1b7332-7e91-406d-9be0-3267d6088c75":"部件号","QueryScheme/query-scheme-6joe/ca1b7332-7e91-406d-9be0-3267d6088c75/placeHolder":"","QueryScheme/query-scheme-6joe/43e15105-ffb4-4967-9703-5dc02d7bb69a":"材质","QueryScheme/query-scheme-6joe/43e15105-ffb4-4967-9703-5dc02d7bb69a/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"出库转跨任务列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momState_9c3953b2_9dy2":"任务状态，0:未完成,1:完成","GridField/momState_9c3953b2_9dy2/enumData/0":"未完成","GridField/momState_9c3953b2_9dy2/enumData/1":"完成","stops_09fa0082_zoh1":"停靠点(南:A,B)(北:B)","GridField/stops_09fa0082_zoh1/editor/stops_09fa0082_4714":"停靠点(南:A,B)(北:B)","GridField/stops_09fa0082_zoh1/editor/TextBox/stops_09fa0082_4714/placeHolder":"","partNo_37919d12_227g":"工号","GridField/partNo_37919d12_227g/editor/partNo_37919d12_gh65":"工号","GridField/partNo_37919d12_227g/editor/TextBox/partNo_37919d12_gh65/placeHolder":"","partDrawingNo_ca1b7332_r8jk":"部件号","GridField/partDrawingNo_ca1b7332_r8jk/editor/partDrawingNo_ca1b7332_yb6l":"部件号","GridField/partDrawingNo_ca1b7332_r8jk/editor/TextBox/partDrawingNo_ca1b7332_yb6l/placeHolder":"","materialQuality_43e15105_2mqh":"材质","GridField/materialQuality_43e15105_2mqh/editor/materialQuality_43e15105_ozn9":"材质","GridField/materialQuality_43e15105_2mqh/editor/TextBox/materialQuality_43e15105_ozn9/placeHolder":"","outsideDiameter_20ac17de_ao6m":"外径","GridField/outsideDiameter_20ac17de_ao6m/editor/outsideDiameter_20ac17de_2oi4":"外径","GridField/outsideDiameter_20ac17de_ao6m/editor/NumberSpinner/outsideDiameter_20ac17de_2oi4/placeHolder":"","wallThickness_84218489_diqz":"壁厚","GridField/wallThickness_84218489_diqz/editor/wallThickness_84218489_sahy":"壁厚","GridField/wallThickness_84218489_diqz/editor/NumberSpinner/wallThickness_84218489_sahy/placeHolder":"","materialLength_68b7640e_48zb":"理论长度 mm","GridField/materialLength_68b7640e_48zb/editor/materialLength_68b7640e_z4u7":"理论长度 mm","GridField/materialLength_68b7640e_48zb/editor/NumberSpinner/materialLength_68b7640e_z4u7/placeHolder":"","materialReallength_7cd24fe6_qkzy":"实际长度 mm","GridField/materialReallength_7cd24fe6_qkzy/editor/materialReallength_7cd24fe6_t6fc":"实际长度 mm","GridField/materialReallength_7cd24fe6_qkzy/editor/NumberSpinner/materialReallength_7cd24fe6_t6fc/placeHolder":"","splicing_7730fe5e_1rdy":"接长形式","GridField/splicing_7730fe5e_1rdy/editor/splicing_7730fe5e_xnyv":"接长形式","GridField/splicing_7730fe5e_1rdy/editor/TextBox/splicing_7730fe5e_xnyv/placeHolder":"","boove1_1985935d_wgeh":"坡口(左:0，1)","GridField/boove1_1985935d_wgeh/editor/boove1_1985935d_jad0":"坡口(左:0，1)","GridField/boove1_1985935d_wgeh/editor/NumberSpinner/boove1_1985935d_jad0/placeHolder":"","boove2_358ebf2a_9f23":"坡口(右:0，1)","GridField/boove2_358ebf2a_9f23/editor/boove2_358ebf2a_a12h":"坡口(右:0，1)","GridField/boove2_358ebf2a_9f23/editor/NumberSpinner/boove2_358ebf2a_a12h/placeHolder":"","materialNumber_c8c8dded_wo71":"管子数量","GridField/materialNumber_c8c8dded_wo71/editor/materialNumber_c8c8dded_gsme":"管子数量","GridField/materialNumber_c8c8dded_wo71/editor/NumberSpinner/materialNumber_c8c8dded_gsme/placeHolder":"","demandQty_242bd660_z15v":"需求数量","GridField/demandQty_242bd660_z15v/editor/demandQty_242bd660_55mb":"需求数量","GridField/demandQty_242bd660_z15v/editor/NumberSpinner/demandQty_242bd660_55mb/placeHolder":"","returnQty_ffca2c36_3drw":"返库数","GridField/returnQty_ffca2c36_3drw/editor/returnQty_ffca2c36_jqdh":"返库数","GridField/returnQty_ffca2c36_3drw/editor/NumberSpinner/returnQty_ffca2c36_jqdh/placeHolder":"","momCreateEdit_CreatedBy_a4c859c6_f6sq":"创建人","GridField/momCreateEdit_CreatedBy_a4c859c6_f6sq/editor/momCreateEdit_CreatedBy_a4c859c6_5l4d":"创建人","GridField/momCreateEdit_CreatedBy_a4c859c6_f6sq/editor/TextBox/momCreateEdit_CreatedBy_a4c859c6_5l4d/placeHolder":"","momCreateEdit_LastChangedOn_a4c859c6_5xuk":"最后修改时间","GridField/momCreateEdit_LastChangedOn_a4c859c6_5xuk/editor/momCreateEdit_LastChangedOn_a4c859c6_6yvs":"最后修改时间","GridField/momCreateEdit_LastChangedOn_a4c859c6_5xuk/editor/DateBox/momCreateEdit_LastChangedOn_a4c859c6_6yvs/placeHolder":"","momCreateEdit_LastChangedBy_a4c859c6_o0mk":"最后修改人","GridField/momCreateEdit_LastChangedBy_a4c859c6_o0mk/editor/momCreateEdit_LastChangedBy_a4c859c6_4q3s":"最后修改人","GridField/momCreateEdit_LastChangedBy_a4c859c6_o0mk/editor/TextBox/momCreateEdit_LastChangedBy_a4c859c6_4q3s/placeHolder":"","momCreateEdit_CreatedOn_a4c859c6_cum7":"创建时间","GridField/momCreateEdit_CreatedOn_a4c859c6_cum7/editor/momCreateEdit_CreatedOn_a4c859c6_1uhr":"创建时间","GridField/momCreateEdit_CreatedOn_a4c859c6_cum7/editor/DateBox/momCreateEdit_CreatedOn_a4c859c6_1uhr/placeHolder":"","momArrivalStatus_25e2c4ec_7eg7":"到达状态","GridField/momArrivalStatus_25e2c4ec_7eg7/enumData/0":"未到达","GridField/momArrivalStatus_25e2c4ec_7eg7/enumData/1":"已到达"}};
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
          const versionKey = "dgmomglsymckzkrwlist/" + langCode + ".json";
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
