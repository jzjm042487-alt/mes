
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgzx-front/jcyqpzlist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"GridField/workshop_workshop_MomFactoryName_0f7d2e32_iyno/editor/TextBox/workshop_workshop_MomFactoryName_0f7d2e32_jpmy/placeHolder":"","QueryScheme/query-scheme-vlyv/0f7d2e32-90f2-449c-ae4a-af323b252203":"工厂名称","QueryScheme/query-scheme-vlyv/0f7d2e32-90f2-449c-ae4a-af323b252203/placeHolder":"","QueryScheme/query-scheme-vlyv/0f7d2e32-90f2-449c-ae4a-af323b252203/control/help/dialogTitle":"","root-component":"","root-layout":"","query-scheme-container-vlyv":"","Section/query-scheme-container-vlyv/mainTitle":"","Section/query-scheme-container-vlyv/subTitle":"","query-scheme-vlyv":"默认筛选方案","QueryScheme/query-scheme-vlyv/filterText":"筛选","QueryScheme/query-scheme-vlyv/6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a":"检测类型","QueryScheme/query-scheme-vlyv/6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a/placeHolder":"","QueryScheme/query-scheme-vlyv/6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a/control/enumValues/0":"硬度","QueryScheme/query-scheme-vlyv/6dc6a4ef-5b3c-4d76-9ae6-c4e223045d5a/control/enumValues/1":"壁厚","QueryScheme/query-scheme-vlyv/36f981f7-4243-4ef0-8c99-a42adc9b3837":"上次检定时间","QueryScheme/query-scheme-vlyv/36f981f7-4243-4ef0-8c99-a42adc9b3837/placeHolder":"","QueryScheme/query-scheme-vlyv/101e822f-f22d-430a-b2fd-7b13b1c5f8ae":"有效期","QueryScheme/query-scheme-vlyv/101e822f-f22d-430a-b2fd-7b13b1c5f8ae/placeHolder":"","QueryScheme/query-scheme-vlyv/9b8544ac-c8da-4aee-8d11-a51570ac1575":"车间名称","QueryScheme/query-scheme-vlyv/9b8544ac-c8da-4aee-8d11-a51570ac1575/placeHolder":"","QueryScheme/query-scheme-vlyv/434942f3-0992-4218-83ad-fe1166dc0b17":"是否超期","QueryScheme/query-scheme-vlyv/434942f3-0992-4218-83ad-fe1166dc0b17/placeHolder":"","QueryScheme/query-scheme-vlyv/434942f3-0992-4218-83ad-fe1166dc0b17/control/enumValues/0":"未超期","QueryScheme/query-scheme-vlyv/434942f3-0992-4218-83ad-fe1166dc0b17/control/enumValues/1":"已超期","QueryScheme/query-scheme-vlyv/7544312a-c5dd-406e-bc3b-5c7f8e5299cc":"仪器编码","QueryScheme/query-scheme-vlyv/7544312a-c5dd-406e-bc3b-5c7f8e5299cc/placeHolder":"","QueryScheme/query-scheme-vlyv/fe4e0908-bda4-474a-9bdd-3ac1653e08ef":"仪器名称","QueryScheme/query-scheme-vlyv/fe4e0908-bda4-474a-9bdd-3ac1653e08ef/placeHolder":"","QueryScheme/query-scheme-vlyv/bb181d07-5472-4690-af60-ca20e142f7ca":"仪器型号","QueryScheme/query-scheme-vlyv/bb181d07-5472-4690-af60-ca20e142f7ca/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"检测仪器配置","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","workshop_workshop_MomFactoryName_0f7d2e32_iyno":"车间名称","GridField/workshop_workshop_MomFactoryName_0f7d2e32_iyno/editor/workshop_workshop_MomFactoryName_0f7d2e32_jpmy":"车间名称","GridField/workshop_workshop_MomFactoryName_0f7d2e32_iyno/editor/LookupEdit/workshop_workshop_MomFactoryName_0f7d2e32_jpmy/placeHolder":"","GridField/workshop_workshop_MomFactoryName_0f7d2e32_iyno/editor/LookupEdit/workshop_workshop_MomFactoryName_0f7d2e32_jpmy/dialogTitle":"","testingInstrumName_fe4e0908_o5u3":"仪器名称","GridField/testingInstrumName_fe4e0908_o5u3/editor/testingInstrumName_fe4e0908_8amy":"仪器名称","GridField/testingInstrumName_fe4e0908_o5u3/editor/TextBox/testingInstrumName_fe4e0908_8amy/placeHolder":"","testingInstrumType_bb181d07_g5ni":"仪器型号","GridField/testingInstrumType_bb181d07_g5ni/editor/testingInstrumType_bb181d07_61lt":"仪器型号","GridField/testingInstrumType_bb181d07_g5ni/editor/TextBox/testingInstrumType_bb181d07_61lt/placeHolder":"","testingInstrumCode_7544312a_1fuk":"仪器编码","GridField/testingInstrumCode_7544312a_1fuk/editor/testingInstrumCode_7544312a_01vg":"仪器编码","GridField/testingInstrumCode_7544312a_1fuk/editor/TextBox/testingInstrumCode_7544312a_01vg/placeHolder":"","detectionType_6dc6a4ef_hdqf":"检测类型","GridField/detectionType_6dc6a4ef_hdqf/enumData/0":"硬度","GridField/detectionType_6dc6a4ef_hdqf/enumData/1":"壁厚","GridField/detectionType_6dc6a4ef_hdqf/enumData/2":"水压","momHardCompe_9aa298dd_ceu6":"是否硬度补偿","GridField/momHardCompe_9aa298dd_ceu6/enumData/0":"否","GridField/momHardCompe_9aa298dd_ceu6/enumData/1":"是","momSerialNumber_b3f659a0_f76k":"顺序号","GridField/momSerialNumber_b3f659a0_f76k/editor/momSerialNumber_b3f659a0_32jt":"顺序号","GridField/momSerialNumber_b3f659a0_f76k/editor/TextBox/momSerialNumber_b3f659a0_32jt/placeHolder":"","lastDetectionTime_36f981f7_szrr":"上次检定时间","GridField/lastDetectionTime_36f981f7_szrr/editor/lastDetectionTime_36f981f7_njbi":"上次检定时间","GridField/lastDetectionTime_36f981f7_szrr/editor/DateBox/lastDetectionTime_36f981f7_njbi/placeHolder":"","validityPeriod_101e822f_8p6b":"有效期","GridField/validityPeriod_101e822f_8p6b/editor/validityPeriod_101e822f_7ihr":"有效期","GridField/validityPeriod_101e822f_8p6b/editor/DateBox/validityPeriod_101e822f_7ihr/placeHolder":"","momCreateEdit_CreatedBy_d0c78e88_962s":"创建人","GridField/momCreateEdit_CreatedBy_d0c78e88_962s/editor/momCreateEdit_CreatedBy_d0c78e88_1335":"创建人","GridField/momCreateEdit_CreatedBy_d0c78e88_962s/editor/TextBox/momCreateEdit_CreatedBy_d0c78e88_1335/placeHolder":"","momCreateEdit_CreatedOn_d0c78e88_849f":"创建时间","GridField/momCreateEdit_CreatedOn_d0c78e88_849f/editor/momCreateEdit_CreatedOn_d0c78e88_ym44":"创建时间","GridField/momCreateEdit_CreatedOn_d0c78e88_849f/editor/DateBox/momCreateEdit_CreatedOn_d0c78e88_ym44/placeHolder":"","momCreateEdit_LastChangedBy_d0c78e88_5mwa":"最后修改人","GridField/momCreateEdit_LastChangedBy_d0c78e88_5mwa/editor/momCreateEdit_LastChangedBy_d0c78e88_u2oo":"最后修改人","GridField/momCreateEdit_LastChangedBy_d0c78e88_5mwa/editor/TextBox/momCreateEdit_LastChangedBy_d0c78e88_u2oo/placeHolder":"","momCreateEdit_LastChangedOn_d0c78e88_htgr":"最后修改时间","GridField/momCreateEdit_LastChangedOn_d0c78e88_htgr/editor/momCreateEdit_LastChangedOn_d0c78e88_2qep":"最后修改时间","GridField/momCreateEdit_LastChangedOn_d0c78e88_htgr/editor/DateBox/momCreateEdit_LastChangedOn_d0c78e88_2qep/placeHolder":"","momBPZJ_dd22dd8e_d0cv":"表盘直径","GridField/momBPZJ_dd22dd8e_d0cv/editor/momBPZJ_dd22dd8e_hqgb":"表盘直径","GridField/momBPZJ_dd22dd8e_d0cv/editor/NumberSpinner/momBPZJ_dd22dd8e_hqgb/placeHolder":"","momBPJD_0226634e_hqyk":"表盘精度","GridField/momBPJD_0226634e_hqyk/editor/momBPJD_0226634e_b48x":"表盘精度","GridField/momBPJD_0226634e_hqyk/editor/NumberSpinner/momBPJD_0226634e_b48x/placeHolder":"","momYBLC_0d212f62_fgix":"仪表量程","GridField/momYBLC_0d212f62_fgix/editor/momYBLC_0d212f62_ywnv":"仪表量程","GridField/momYBLC_0d212f62_fgix/editor/TextBox/momYBLC_0d212f62_ywnv/placeHolder":"","momYDJLX_d4cbade1_kpcl":"硬度计类型","GridField/momYDJLX_d4cbade1_kpcl/enumData/0":"里式","GridField/momYDJLX_d4cbade1_kpcl/enumData/1":"布式"}};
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
          const versionKey = "jcyqpzlist/" + langCode + ".json";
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
