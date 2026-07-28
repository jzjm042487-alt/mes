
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-tk-front/tkstjllist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/52b7f825-1636-4c75-b9e0-5848cb962271":"主键","QueryScheme/query-scheme-1/52b7f825-1636-4c75-b9e0-5848cb962271/placeHolder":"","QueryScheme/query-scheme-1/4c0235e3-6601-46d7-a4fd-8c63d5e59272":"版本","QueryScheme/query-scheme-1/4c0235e3-6601-46d7-a4fd-8c63d5e59272/placeHolder":"","QueryScheme/query-scheme-1/e0b0d77a-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/e0b0d77a-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/e0b0d77a-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/e0b0d77a-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/e0b0d77a-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/e0b0d77a-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/e0b0d77a-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/e0b0d77a-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/e0b0d77a-a671-4a90-82ba-273972ffa1ab":"创建人ID","QueryScheme/query-scheme-1/e0b0d77a-a671-4a90-82ba-273972ffa1ab/placeHolder":"","QueryScheme/query-scheme-1/e0b0d77a-bc80-478d-a669-a4728588686c":"最后修改人ID","QueryScheme/query-scheme-1/e0b0d77a-bc80-478d-a669-a4728588686c/placeHolder":"","QueryScheme/query-scheme-1/c2a0b333-847c-4233-8fc3-1b8e53fe1a0b":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/c2a0b333-847c-4233-8fc3-1b8e53fe1a0b/placeHolder":"","QueryScheme/query-scheme-1/c2a0b333-847c-4233-8fc3-1b8e53fe1a0b/control/enumValues/true":"true","QueryScheme/query-scheme-1/c2a0b333-847c-4233-8fc3-1b8e53fe1a0b/control/enumValues/false":"false","QueryScheme/query-scheme-1/555edfe7-6172-4534-867e-2469b93c55f8":"任务编号","QueryScheme/query-scheme-1/555edfe7-6172-4534-867e-2469b93c55f8/placeHolder":"","QueryScheme/query-scheme-1/d5fde77f-7efc-4441-a630-6e1d299b9de1":"任务状态","QueryScheme/query-scheme-1/d5fde77f-7efc-4441-a630-6e1d299b9de1/placeHolder":"","QueryScheme/query-scheme-1/d5fde77f-7efc-4441-a630-6e1d299b9de1/control/enumValues/0":"进行中","QueryScheme/query-scheme-1/d5fde77f-7efc-4441-a630-6e1d299b9de1/control/enumValues/1":"已完成","QueryScheme/query-scheme-1/406b63d2-d9c1-40a1-b0d7-78c9825e5a53":"刷题人","QueryScheme/query-scheme-1/406b63d2-d9c1-40a1-b0d7-78c9825e5a53/placeHolder":"","QueryScheme/query-scheme-1/ecb49a81-e6bc-47b3-92c8-d45e8dd10c70":"刷题人","QueryScheme/query-scheme-1/ecb49a81-e6bc-47b3-92c8-d45e8dd10c70/placeHolder":"","QueryScheme/query-scheme-1/0b8751d1-6add-4e64-ad68-e760878bf4b5":"开始时间","QueryScheme/query-scheme-1/0b8751d1-6add-4e64-ad68-e760878bf4b5/placeHolder":"","QueryScheme/query-scheme-1/8bfa4710-e9f1-409b-b30d-8d3e76f363a7":"结束时间","QueryScheme/query-scheme-1/8bfa4710-e9f1-409b-b30d-8d3e76f363a7/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"刷题记录列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","modalcontainer_0740":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","taskNumber_555edfe7_pbie":"任务编号","taskStatus_d5fde77f_y45t":"任务状态","GridField/taskStatus_d5fde77f_y45t/enumData/0":"进行中","GridField/taskStatus_d5fde77f_y45t/enumData/1":"已完成","stUser_ecb49a81_99u8":"刷题人","startTime_0b8751d1_9iha":"开始时间","endTime_8bfa4710_sisv":"结束时间","modalcontainer_0740_tkstjlmxwh_tkMainId_3b381309_c7e9":"题库主表Id","modalcontainer_0740_tkstjlmxwh_GridField/tkMainId_3b381309_c7e9/editor/tkMainId_3b381309_eu8n":"题库主表Id","modalcontainer_0740_tkstjlmxwh_GridField/tkMainId_3b381309_c7e9/editor/TextBox/tkMainId_3b381309_eu8n/placeHolder":"","modalcontainer_0740_tkstjlmxwh_tkChildId_44306d51_b1ns":"题库子表Id","modalcontainer_0740_tkstjlmxwh_GridField/tkChildId_44306d51_b1ns/editor/tkChildId_44306d51_s7cq":"题库子表Id","modalcontainer_0740_tkstjlmxwh_GridField/tkChildId_44306d51_b1ns/editor/TextBox/tkChildId_44306d51_s7cq/placeHolder":"","modalcontainer_0740_tkstjlmxwh_root-component":"","modalcontainer_0740_tkstjlmxwh_root-layout":"","modalcontainer_0740_tkstjlmxwh_page-header":"","modalcontainer_0740_tkstjlmxwh_header-nav":"","modalcontainer_0740_tkstjlmxwh_header-title-container":"","modalcontainer_0740_tkstjlmxwh_page-header-title":"","modalcontainer_0740_tkstjlmxwh_title":"题库刷题记录维护","modalcontainer_0740_tkstjlmxwh_page-header-toolbar":"","modalcontainer_0740_tkstjlmxwh_button-add":"新增","modalcontainer_0740_tkstjlmxwh_button-edit":"编辑","modalcontainer_0740_tkstjlmxwh_button-save":"保存","modalcontainer_0740_tkstjlmxwh_button-cancel":"取消","modalcontainer_0740_tkstjlmxwh_main-container":"","modalcontainer_0740_tkstjlmxwh_like-card-container":"","modalcontainer_0740_tkstjlmxwh_basic-form-component-ref":"","modalcontainer_0740_tkstjlmxwh_detail-container":"","modalcontainer_0740_tkstjlmxwh_detail-section":"","modalcontainer_0740_tkstjlmxwh_Section/detail-section/mainTitle":"","modalcontainer_0740_tkstjlmxwh_Section/detail-section/subTitle":"","modalcontainer_0740_tkstjlmxwh_detail-tab":"","modalcontainer_0740_tkstjlmxwh_dgmomglsymstjlmxb-tab-page":"刷题记录明细表","modalcontainer_0740_tkstjlmxwh_dgmomglsymstjlmxb-component-ref":"","modalcontainer_0740_tkstjlmxwh_dgmomglsymstjlmxb-tab-toolbar":"","modalcontainer_0740_tkstjlmxwh_dgmomglsymstjlmxbAddButton":"新增","modalcontainer_0740_tkstjlmxwh_dgmomglsymstjlmxbRemoveButton":"删除","modalcontainer_0740_tkstjlmxwh_basic-form-component":"","modalcontainer_0740_tkstjlmxwh_basic-form-section":"","modalcontainer_0740_tkstjlmxwh_Section/basic-form-section/mainTitle":"基本信息","modalcontainer_0740_tkstjlmxwh_Section/basic-form-section/subTitle":"","modalcontainer_0740_tkstjlmxwh_basic-form-layout":"","modalcontainer_0740_tkstjlmxwh_taskNumber_c901f2db_l7gc":"任务编号","modalcontainer_0740_tkstjlmxwh_TextBox/taskNumber_c901f2db_l7gc/placeHolder":"","modalcontainer_0740_tkstjlmxwh_taskStatus_ab95b8d2_wybw":"任务状态","modalcontainer_0740_tkstjlmxwh_EnumField/taskStatus_ab95b8d2_wybw/placeHolder":"","modalcontainer_0740_tkstjlmxwh_EnumField/taskStatus_ab95b8d2_wybw/enumData/0":"进行中","modalcontainer_0740_tkstjlmxwh_EnumField/taskStatus_ab95b8d2_wybw/enumData/1":"已完成","modalcontainer_0740_tkstjlmxwh_stUser_51268be6_zwhs":"刷题人","modalcontainer_0740_tkstjlmxwh_TextBox/stUser_51268be6_zwhs/placeHolder":"","modalcontainer_0740_tkstjlmxwh_startTime_b7585700_n9ae":"开始时间","modalcontainer_0740_tkstjlmxwh_DateBox/startTime_b7585700_n9ae/placeHolder":"","modalcontainer_0740_tkstjlmxwh_endTime_5f2ef118_zwbl":"结束时间","modalcontainer_0740_tkstjlmxwh_DateBox/endTime_5f2ef118_zwbl/placeHolder":"","modalcontainer_0740_tkstjlmxwh_dgmomglsymstjlmxb-component":"","modalcontainer_0740_tkstjlmxwh_dgmomglsymstjlmxb-component-layout":"","modalcontainer_0740_tkstjlmxwh_dataGrid_dgmomglsymstjlmxb":"","modalcontainer_0740_tkstjlmxwh_DataGrid/dataGrid_dgmomglsymstjlmxb/lineNumberTitle":"","modalcontainer_0740_tkstjlmxwh_DataGrid/dataGrid_dgmomglsymstjlmxb/OperateEditButton":"编辑","modalcontainer_0740_tkstjlmxwh_DataGrid/dataGrid_dgmomglsymstjlmxb/OperateDeleteButton":"删除","modalcontainer_0740_tkstjlmxwh_DataGrid/dataGrid_dgmomglsymstjlmxb/OperateColumn":"操作","modalcontainer_0740_tkstjlmxwh_tkChildId_9bfda0fb_ybat":"题库子表Id","modalcontainer_0740_tkstjlmxwh_GridField/tkChildId_9bfda0fb_ybat/editor/tkChildId_9bfda0fb_jrt9":"题库子表Id","modalcontainer_0740_tkstjlmxwh_GridField/tkChildId_9bfda0fb_ybat/editor/TextBox/tkChildId_9bfda0fb_jrt9/placeHolder":"","modalcontainer_0740_tkstjlmxwh_tkMainId_54cea667_xzm8":"题库主表Id","modalcontainer_0740_tkstjlmxwh_GridField/tkMainId_54cea667_xzm8/editor/tkMainId_54cea667_ufmw":"题库主表Id","modalcontainer_0740_tkstjlmxwh_GridField/tkMainId_54cea667_xzm8/editor/TextBox/tkMainId_54cea667_ufmw/placeHolder":"","modalcontainer_0740_tkstjlmxwh_bcChooseAnswer_0bcc7345_ocl5":"本次答案","modalcontainer_0740_tkstjlmxwh_GridField/bcChooseAnswer_0bcc7345_ocl5/editor/bcChooseAnswer_0bcc7345_jkld":"本次答案","modalcontainer_0740_tkstjlmxwh_GridField/bcChooseAnswer_0bcc7345_ocl5/editor/TextBox/bcChooseAnswer_0bcc7345_jkld/placeHolder":"","modalcontainer_0740_tkstjlmxwh_stNumber_bec6fda7_yezi":"刷题次数","modalcontainer_0740_tkstjlmxwh_GridField/stNumber_bec6fda7_yezi/editor/stNumber_bec6fda7_xyju":"刷题次数","modalcontainer_0740_tkstjlmxwh_GridField/stNumber_bec6fda7_yezi/editor/NumberSpinner/stNumber_bec6fda7_xyju/placeHolder":"","modalcontainer_0740_tkstjlmxwh_isCorrect_5963aed0_wkzc":"是否正确","modalcontainer_0740_tkstjlmxwh_GridField/isCorrect_5963aed0_wkzc/enumData/0":" ","modalcontainer_0740_tkstjlmxwh_GridField/isCorrect_5963aed0_wkzc/enumData/1":"正确","modalcontainer_0740_tkstjlmxwh_GridField/isCorrect_5963aed0_wkzc/enumData/2":"错误"}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-tk-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "tkstjllist/" + langCode + ".json";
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
