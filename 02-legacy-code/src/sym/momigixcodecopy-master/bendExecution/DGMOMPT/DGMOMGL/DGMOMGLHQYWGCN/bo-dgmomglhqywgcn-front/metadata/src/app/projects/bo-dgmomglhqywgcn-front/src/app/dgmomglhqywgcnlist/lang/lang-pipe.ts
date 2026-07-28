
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgcn-front/dgmomglhqywgcnlist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"GridField/momBJSCtype_MomBJSCtype_MomPartType_d2e5037e_idq8/editor/TextBox/momBJSCtype_MomBJSCtype_MomPartType_d2e5037e_faq6/placeHolder":"","momBJSCtype_MomBJSCtype_MomPartType_d2e5037e_idq8":"部件类型","GridField/momBJSCtype_MomBJSCtype_MomPartType_d2e5037e_idq8/editor/momBJSCtype_MomBJSCtype_MomPartType_d2e5037e_faq6":"部件类型","GridField/momBJSCtype_MomBJSCtype_MomPartType_d2e5037e_idq8/editor/LookupEdit/momBJSCtype_MomBJSCtype_MomPartType_d2e5037e_faq6/placeHolder":"","GridField/momBJSCtype_MomBJSCtype_MomPartType_d2e5037e_idq8/editor/LookupEdit/momBJSCtype_MomBJSCtype_MomPartType_d2e5037e_faq6/dialogTitle":"","GridField/momBJSCtype_MomBJSCtype_MomPartType_6d5e3984_fnr1/editor/TextBox/momBJSCtype_MomBJSCtype_MomPartType_6d5e3984_9wjs/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"弯管产能列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momLineType_73b999e3_bz4q":"线别","GridField/momLineType_73b999e3_bz4q/enumData/0":"自动线","GridField/momLineType_73b999e3_bz4q/enumData/1":"手工线","momRNumber_1b58e7b9_o7i2":"R数量","GridField/momRNumber_1b58e7b9_o7i2/enumData/0":"单R","GridField/momRNumber_1b58e7b9_o7i2/enumData/1":"双R","GridField/momRNumber_1b58e7b9_o7i2/enumData/2":"手弯","GridField/momRNumber_1b58e7b9_o7i2/enumData/3":"挤压","GridField/momRNumber_1b58e7b9_o7i2/enumData/4":"机弯","momNumber_f4eaf5d9_jskw":"7跨弯管头数(头/班)","GridField/momNumber_f4eaf5d9_jskw/editor/momNumber_f4eaf5d9_m61t":"7跨弯管头数(头/班)","GridField/momNumber_f4eaf5d9_jskw/editor/NumberSpinner/momNumber_f4eaf5d9_m61t/placeHolder":"","momBJSCtype_MomBJSCtype_MomPartType_6d5e3984_fnr1":"部件类型","GridField/momBJSCtype_MomBJSCtype_MomPartType_6d5e3984_fnr1/editor/momBJSCtype_MomBJSCtype_MomPartType_6d5e3984_9wjs":"部件类型","GridField/momBJSCtype_MomBJSCtype_MomPartType_6d5e3984_fnr1/editor/LookupEdit/momBJSCtype_MomBJSCtype_MomPartType_6d5e3984_9wjs/placeHolder":"","GridField/momBJSCtype_MomBJSCtype_MomPartType_6d5e3984_fnr1/editor/LookupEdit/momBJSCtype_MomBJSCtype_MomPartType_6d5e3984_9wjs/dialogTitle":"","momSingleProcessingTime_6caa2dd7_q57v":"单头加工时长","GridField/momSingleProcessingTime_6caa2dd7_q57v/editor/momSingleProcessingTime_6caa2dd7_fjvl":"单头加工时长","GridField/momSingleProcessingTime_6caa2dd7_q57v/editor/NumberSpinner/momSingleProcessingTime_6caa2dd7_fjvl/placeHolder":"","workshopCode_6b99f2bf_77bb":"车间编码","GridField/workshopCode_6b99f2bf_77bb/enumData/0":"A102","GridField/workshopCode_6b99f2bf_77bb/enumData/1":"A102_2","bendMachineEquipment_3ade5dbc_ktzq":"弯管机设备","GridField/bendMachineEquipment_3ade5dbc_ktzq/editor/bendMachineEquipment_3ade5dbc_smnb":"弯管机设备","GridField/bendMachineEquipment_3ade5dbc_ktzq/editor/TextBox/bendMachineEquipment_3ade5dbc_smnb/placeHolder":"","minWallThick_a538c0ac_ddja":"最低壁厚范围","GridField/minWallThick_a538c0ac_ddja/editor/minWallThick_a538c0ac_336m":"最低壁厚范围","GridField/minWallThick_a538c0ac_ddja/editor/NumberSpinner/minWallThick_a538c0ac_336m/placeHolder":"","minWallThickComparator_ec3fe157_lt4p":"壁厚最小值比较符","GridField/minWallThickComparator_ec3fe157_lt4p/enumData/0":">","GridField/minWallThickComparator_ec3fe157_lt4p/enumData/1":">=","maxWallThick_78625e8c_vjx8":"最高壁厚范围","GridField/maxWallThick_78625e8c_vjx8/editor/maxWallThick_78625e8c_m6no":"最高壁厚范围","GridField/maxWallThick_78625e8c_vjx8/editor/NumberSpinner/maxWallThick_78625e8c_m6no/placeHolder":"","maxWallThickComparator_ee6d6092_mxbh":"壁厚最大值比较符","GridField/maxWallThickComparator_ee6d6092_mxbh/enumData/0":"<","GridField/maxWallThickComparator_ee6d6092_mxbh/enumData/1":"<=","momCreateEdit_CreatedBy_e986bef9_pyqh":"创建人","GridField/momCreateEdit_CreatedBy_e986bef9_pyqh/editor/momCreateEdit_CreatedBy_e986bef9_i37i":"创建人","GridField/momCreateEdit_CreatedBy_e986bef9_pyqh/editor/TextBox/momCreateEdit_CreatedBy_e986bef9_i37i/placeHolder":"","momCreateEdit_CreatedOn_e986bef9_3zgi":"创建时间","GridField/momCreateEdit_CreatedOn_e986bef9_3zgi/editor/momCreateEdit_CreatedOn_e986bef9_y2v7":"创建时间","GridField/momCreateEdit_CreatedOn_e986bef9_3zgi/editor/DateBox/momCreateEdit_CreatedOn_e986bef9_y2v7/placeHolder":"","momCreateEdit_LastChangedBy_e986bef9_g14h":"最后修改人","GridField/momCreateEdit_LastChangedBy_e986bef9_g14h/editor/momCreateEdit_LastChangedBy_e986bef9_45fu":"最后修改人","GridField/momCreateEdit_LastChangedBy_e986bef9_g14h/editor/TextBox/momCreateEdit_LastChangedBy_e986bef9_45fu/placeHolder":"","momCreateEdit_LastChangedOn_e986bef9_sbuu":"最后修改时间","GridField/momCreateEdit_LastChangedOn_e986bef9_sbuu/editor/momCreateEdit_LastChangedOn_e986bef9_9zkg":"最后修改时间","GridField/momCreateEdit_LastChangedOn_e986bef9_sbuu/editor/DateBox/momCreateEdit_LastChangedOn_e986bef9_9zkg/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgcn-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglhqywgcnlist/" + langCode + ".json";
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
