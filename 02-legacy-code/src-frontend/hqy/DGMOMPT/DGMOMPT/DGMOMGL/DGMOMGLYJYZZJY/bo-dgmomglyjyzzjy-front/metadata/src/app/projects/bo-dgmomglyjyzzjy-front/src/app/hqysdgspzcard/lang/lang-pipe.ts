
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjy-front/hqysdgspzcard/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"TextBox/workshop_Workshop_MomFactoryName_e04de722_tjto/placeHolder":"","GridField/process_Process_MomProcessName_117412b1_vzbq/editor/TextBox/process_Process_MomProcessName_117412b1_s7g6/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"实动工时配置维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","hqysdgspzmx-tab-page":"实动工时配置明细","hqysdgspzmx-component-ref":"","hqysdgspzmx-tab-toolbar":"","hqysdgspzmxAddButton":"新增","hqysdgspzmxRemoveButton":"删除","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","processName_fb5bcb45_flcw":"工序名称","TextBox/processName_fb5bcb45_flcw/placeHolder":"","processCode_7b742922_smos":"工序编码","TextBox/processCode_7b742922_smos/placeHolder":"","workshop_Workshop_MomFactoryName_e04de722_tjto":"工厂名称","LookupEdit/workshop_Workshop_MomFactoryName_e04de722_tjto/placeHolder":"","LookupEdit/workshop_Workshop_MomFactoryName_e04de722_tjto/dialogTitle":"","type_a28670ca_reh5":"类型","EnumField/type_a28670ca_reh5/placeHolder":"","EnumField/type_a28670ca_reh5/enumData/0":"产能计算","EnumField/type_a28670ca_reh5/enumData/1":"工序对比","processGroup_78e43918_b1uj":"工序分组","TextBox/processGroup_78e43918_b1uj/placeHolder":"","workingDays_960294b3_zd28":"工作天数","NumberSpinner/workingDays_960294b3_zd28/placeHolder":"","numberOfWorkers_a3911ccb_be50":"作业人数","NumberSpinner/numberOfWorkers_a3911ccb_be50/placeHolder":"","dailyWorkingHours_6073720a_vm3r":"每日工时","NumberSpinner/dailyWorkingHours_6073720a_vm3r/placeHolder":"","coefficient1_5a243d2b_scrp":"系数1","TextBox/coefficient1_5a243d2b_scrp/placeHolder":"","coefficient2_e1feef42_ae4u":"系数2","TextBox/coefficient2_e1feef42_ae4u/placeHolder":"","coefficient3_da779760_fef1":"系数3","TextBox/coefficient3_da779760_fef1/placeHolder":"","hqysdgspzmx-component":"","hqysdgspzmx-component-layout":"","dataGrid_hqysdgspzmx":"","DataGrid/dataGrid_hqysdgspzmx/lineNumberTitle":"","DataGrid/dataGrid_hqysdgspzmx/OperateEditButton":"编辑","DataGrid/dataGrid_hqysdgspzmx/OperateDeleteButton":"删除","DataGrid/dataGrid_hqysdgspzmx/OperateColumn":"操作","process_Process_MomProcessName_117412b1_vzbq":"工序名称","GridField/process_Process_MomProcessName_117412b1_vzbq/editor/process_Process_MomProcessName_117412b1_s7g6":"工序名称","GridField/process_Process_MomProcessName_117412b1_vzbq/editor/LookupEdit/process_Process_MomProcessName_117412b1_s7g6/placeHolder":"","GridField/process_Process_MomProcessName_117412b1_vzbq/editor/LookupEdit/process_Process_MomProcessName_117412b1_s7g6/dialogTitle":"","process_Process_MomProcessCode_61dac117_go8m":"工序编码","GridField/process_Process_MomProcessCode_61dac117_go8m/editor/process_Process_MomProcessCode_61dac117_lvfq":"工序编码","GridField/process_Process_MomProcessCode_61dac117_go8m/editor/TextBox/process_Process_MomProcessCode_61dac117_lvfq/placeHolder":"","process_Process_MomProcessContent_9447948f_zekv":"工序内容","GridField/process_Process_MomProcessContent_9447948f_zekv/editor/process_Process_MomProcessContent_9447948f_jngh":"工序内容","GridField/process_Process_MomProcessContent_9447948f_zekv/editor/MultiTextBox/process_Process_MomProcessContent_9447948f_jngh/placeHolder":"","coefficient1_d7b975fc_aarz":"系数1","GridField/coefficient1_d7b975fc_aarz/editor/coefficient1_d7b975fc_7wrd":"系数1","GridField/coefficient1_d7b975fc_aarz/editor/TextBox/coefficient1_d7b975fc_7wrd/placeHolder":"","coefficient2_a7b26477_0c3t":"系数2","GridField/coefficient2_a7b26477_0c3t/editor/coefficient2_a7b26477_hf4h":"系数2","GridField/coefficient2_a7b26477_0c3t/editor/TextBox/coefficient2_a7b26477_hf4h/placeHolder":""}};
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
          const versionKey = "hqysdgspzcard/" + langCode + ".json";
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
