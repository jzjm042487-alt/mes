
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/ljlysqlist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"GridField/momDistributionStatus_35973ec2_uais/enumData/wff":"未发放","GridField/momDistributionStatus_35973ec2_uais/enumData/yff":"已发放","GridField/momDistributionStatus_35973ec2_uais/enumData/gb":"关闭","QueryScheme/query-scheme-8hku/c0762176-41e7-4e7e-b95a-e7979379298f":"申请人","QueryScheme/query-scheme-8hku/c0762176-41e7-4e7e-b95a-e7979379298f/placeHolder":"","QueryScheme/query-scheme-8hku/35973ec2-2716-4bda-96a3-ad9093b09ea2/control/enumValues/wff":"未发放","QueryScheme/query-scheme-8hku/35973ec2-2716-4bda-96a3-ad9093b09ea2/control/enumValues/yff":"已发放","QueryScheme/query-scheme-8hku/35973ec2-2716-4bda-96a3-ad9093b09ea2/control/enumValues/gb":"关闭","QueryScheme/query-scheme-8hku/35973ec2-2716-4bda-96a3-ad9093b09ea2/control/enumValues/bfff":"部分发放","root-component":"","root-layout":"","query-scheme-container-8hku":"","Section/query-scheme-container-8hku/mainTitle":"","Section/query-scheme-container-8hku/subTitle":"","query-scheme-8hku":"默认筛选方案","QueryScheme/query-scheme-8hku/filterText":"筛选","QueryScheme/query-scheme-8hku/924614c6-06f5-49b8-9f93-2aaa055f74d0":"工号","QueryScheme/query-scheme-8hku/924614c6-06f5-49b8-9f93-2aaa055f74d0/placeHolder":"","QueryScheme/query-scheme-8hku/282ab519-8be5-44ef-935c-1187ea906fe0":"部件号","QueryScheme/query-scheme-8hku/282ab519-8be5-44ef-935c-1187ea906fe0/placeHolder":"","QueryScheme/query-scheme-8hku/8db7df9c-0692-4fda-bde5-7ca249b1a294":"仓库","QueryScheme/query-scheme-8hku/8db7df9c-0692-4fda-bde5-7ca249b1a294/placeHolder":"","QueryScheme/query-scheme-8hku/d0cc548b-f54c-4029-848f-c30a66752760":"零件图号","QueryScheme/query-scheme-8hku/d0cc548b-f54c-4029-848f-c30a66752760/placeHolder":"","QueryScheme/query-scheme-8hku/2ce5bb49-169e-4235-8015-7ba4c7c7f42d":"零件名称","QueryScheme/query-scheme-8hku/2ce5bb49-169e-4235-8015-7ba4c7c7f42d/placeHolder":"","QueryScheme/query-scheme-8hku/35973ec2-2716-4bda-96a3-ad9093b09ea2":"发放状态","QueryScheme/query-scheme-8hku/35973ec2-2716-4bda-96a3-ad9093b09ea2/placeHolder":"","QueryScheme/query-scheme-8hku/35973ec2-2716-4bda-96a3-ad9093b09ea2/control/enumValues/0":"未发放","QueryScheme/query-scheme-8hku/35973ec2-2716-4bda-96a3-ad9093b09ea2/control/enumValues/1":"已发放","QueryScheme/query-scheme-8hku/35973ec2-2716-4bda-96a3-ad9093b09ea2/control/enumValues/2":"关闭","QueryScheme/query-scheme-8hku/35973ec2-2716-4bda-96a3-ad9093b09ea2/control/enumValues/3":"部分发放","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"零件领用申请","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","toolBarItem-20y7":"发放","toolBarItem-j5r8":"关闭","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momCode_ff62fdc7_lqln":"单据编号","GridField/momCode_ff62fdc7_lqln/editor/momCode_ff62fdc7_0r77":"单据编号","GridField/momCode_ff62fdc7_lqln/editor/TextBox/momCode_ff62fdc7_0r77/placeHolder":"","momWarehouse_8db7df9c_8tfj":"仓库","GridField/momWarehouse_8db7df9c_8tfj/editor/momWarehouse_8db7df9c_mxfa":"仓库","GridField/momWarehouse_8db7df9c_8tfj/editor/TextBox/momWarehouse_8db7df9c_mxfa/placeHolder":"","momReservoirArea_679dcba7_8cgm":"库区","GridField/momReservoirArea_679dcba7_8cgm/editor/momReservoirArea_679dcba7_6c64":"库区","GridField/momReservoirArea_679dcba7_8cgm/editor/TextBox/momReservoirArea_679dcba7_6c64/placeHolder":"","momGoodsalLocation_5aced33a_nde5":"货位","GridField/momGoodsalLocation_5aced33a_nde5/editor/momGoodsalLocation_5aced33a_0sat":"货位","GridField/momGoodsalLocation_5aced33a_nde5/editor/TextBox/momGoodsalLocation_5aced33a_0sat/placeHolder":"","momDistributionStatus_35973ec2_uais":"发放状态","GridField/momDistributionStatus_35973ec2_uais/enumData/0":"未发放","GridField/momDistributionStatus_35973ec2_uais/enumData/1":"已发放","GridField/momDistributionStatus_35973ec2_uais/enumData/2":"关闭","GridField/momDistributionStatus_35973ec2_uais/enumData/3":"部分发放","momJobNumber_924614c6_irrk":"工号","GridField/momJobNumber_924614c6_irrk/editor/momJobNumber_924614c6_7krn":"工号","GridField/momJobNumber_924614c6_irrk/editor/TextBox/momJobNumber_924614c6_7krn/placeHolder":"","momPartDrawingNumber_282ab519_vnp1":"部件号","GridField/momPartDrawingNumber_282ab519_vnp1/editor/momPartDrawingNumber_282ab519_juws":"部件号","GridField/momPartDrawingNumber_282ab519_vnp1/editor/TextBox/momPartDrawingNumber_282ab519_juws/placeHolder":"","momComponentDrawingNo_d0cc548b_1zy6":"零件图号","GridField/momComponentDrawingNo_d0cc548b_1zy6/editor/momComponentDrawingNo_d0cc548b_1bam":"零件图号","GridField/momComponentDrawingNo_d0cc548b_1zy6/editor/TextBox/momComponentDrawingNo_d0cc548b_1bam/placeHolder":"","momComponentName_2ce5bb49_1esa":"零件名称","GridField/momComponentName_2ce5bb49_1esa/editor/momComponentName_2ce5bb49_eq30":"零件名称","GridField/momComponentName_2ce5bb49_1esa/editor/TextBox/momComponentName_2ce5bb49_eq30/placeHolder":"","momSeqNo_ff802ea7_5u47":"序号","GridField/momSeqNo_ff802ea7_5u47/editor/momSeqNo_ff802ea7_88df":"序号","GridField/momSeqNo_ff802ea7_5u47/editor/TextBox/momSeqNo_ff802ea7_88df/placeHolder":"","momMrl_85d21e3b_eavl":"材质","GridField/momMrl_85d21e3b_eavl/editor/momMrl_85d21e3b_4n7k":"材质","GridField/momMrl_85d21e3b_eavl/editor/TextBox/momMrl_85d21e3b_4n7k/placeHolder":"","momSpecifications_592cb150_3cvt":"规格","GridField/momSpecifications_592cb150_3cvt/editor/momSpecifications_592cb150_7hyp":"规格","GridField/momSpecifications_592cb150_3cvt/editor/TextBox/momSpecifications_592cb150_7hyp/placeHolder":"","momApplyer_c0762176_eoot":"申请人","GridField/momApplyer_c0762176_eoot/editor/momApplyer_c0762176_dibe":"申请人","GridField/momApplyer_c0762176_eoot/editor/TextBox/momApplyer_c0762176_dibe/placeHolder":"","momApplyTime_2c4e85c9_h6u7":"申请时间","GridField/momApplyTime_2c4e85c9_h6u7/editor/momApplyTime_2c4e85c9_mztk":"申请时间","GridField/momApplyTime_2c4e85c9_h6u7/editor/DateBox/momApplyTime_2c4e85c9_mztk/placeHolder":"","momApplyNumber_26e7a2fd_mg5a":"申请数量","GridField/momApplyNumber_26e7a2fd_mg5a/editor/momApplyNumber_26e7a2fd_p1zd":"申请数量","GridField/momApplyNumber_26e7a2fd_mg5a/editor/NumberSpinner/momApplyNumber_26e7a2fd_p1zd/placeHolder":"","momHasGrantNumber_c6423a99_j9oo":"已发放数量","GridField/momHasGrantNumber_c6423a99_j9oo/editor/momHasGrantNumber_c6423a99_xe9j":"已发放数量","GridField/momHasGrantNumber_c6423a99_j9oo/editor/NumberSpinner/momHasGrantNumber_c6423a99_xe9j/placeHolder":"","momInventory_fce8dd6b_bl34":"零件库存","GridField/momInventory_fce8dd6b_bl34/editor/momInventory_fce8dd6b_pkjk":"零件库存","GridField/momInventory_fce8dd6b_bl34/editor/NumberSpinner/momInventory_fce8dd6b_pkjk/placeHolder":"","momGrantNumber_37307266_erdo":"发放数量","GridField/momGrantNumber_37307266_erdo/editor/momGrantNumber_37307266_ssyu":"发放数量","GridField/momGrantNumber_37307266_erdo/editor/NumberSpinner/momGrantNumber_37307266_ssyu/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "ljlysqlist/" + langCode + ".json";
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
