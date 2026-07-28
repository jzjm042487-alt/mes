
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, FORM_METADATA_ID_TOKEN, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';
import { WEBAPI_PREFIX_TOKEN } from '@farris/ui-common';

import { FocusInvalidService } from '@farris/command-services';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer7725reportdeviceconBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer7725reportdeviceconDGMOMGLSCZXBZBGRepository } from '../../models/dgmomglsczxbzbgrepository';
import { Modalcontainer7725reportdeviceconLangService } from '../../lang/lang-pipe';

import { Modalcontainer7725reportdeviceconBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer7725reportdeviceconBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'ReportDeviceCon-3khl-component_reportdevicecon_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer7725reportdeviceconDGMOMGLSCZXBZBGRepository },
        Modalcontainer7725reportdeviceconLangService,
        { provide: NAMESPACE, useValue: 'ReportDeviceCon-3khl-component_reportdevicecon' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer7725reportdeviceconBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer7725reportdeviceconBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer7725reportdeviceconBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer7725reportdeviceconBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer7725reportdeviceconBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer7725reportdeviceconLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
        private sanitizer: DomSanitizer,
        public injector: Injector
    ) {
        super(injector);
        this.lang = localStorage.getItem('languageCode') || "zh-CHS";
        this.viewModel.verifycationChanged.subscribe((verifyInformations: any) => {
            this.focusInvalidService.focusInvalidInput(verifyInformations, this.rootElement);
        });

        if (this.frmI18nSettingService) {
            const i18nSetting = this.frmI18nSettingService.getSetting();
            if (i18nSetting && i18nSetting.languages && i18nSetting.languages.length > 0) {
                i18nSetting.languages.forEach((item) => {
                    this.enabledLanguageList.push({
                        code: item.code,
                        name: item.name
                    });
                });
            } else {
                console.warn("get current enable languages is null. if this occurs,please ensure the form into the framework.");
                this.enabledLanguageList.push({ "code": "en", "name": "English" });
                this.enabledLanguageList.push({ "code": "zh-CHS", "name": "中文简体" });
            }
        }
    }
    ngOnInit() {
            
        if (this.keybindingService) {
            this.viewModel.keybindingMap.forEach((keyBinding, method) => {
                this.keybindingService.register(keyBinding, () => {
                    return this.viewModel[method]();
                });
            });
        }
        this.onFormLoad(); 
    }

    ngAfterViewInit(): void {
        super.ngAfterViewInit();
    }

    ngOnDestroy(): void {
        // 增加表单的自我销毁
        this.context.dispose && this.context.dispose();
        this.context = null;
        this.subscription = null;
        this.declaration = null;
        this.wizardSer = null;
        this.keybindingService = null;
        this.langService = null;
        this.route = null;
        this.router = null;
        this.rootElement = null;
        this.localizationService = null;
        this.frmI18nSettingService = null;
        
        this.focusInvalidService = null;
        this.sanitizer = null;
        this.injector = null;
        this.enabledLanguageList = [];

    }

    handleSizeChange(size: any) {
        this.size = size;
    } 

    public onFormLoad() {
    } 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_Section/basic-form-section/mainTitle", this.lang, "报工设备确认");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_Section/basic-form-section/subTitle", this.lang, "");

    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty_128ee0fd_0ij7_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_NumericBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty_128ee0fd_0ij7/placeHolder", this.lang, "");
    momDispatchOrderDetailMomDispatchOrderDetailDispatchOrderIdQty128ee0fd0ij7TextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 0,
    }
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_finishedNum_04192d9b_79pm_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_NumericBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_finishedNum_04192d9b_79pm/placeHolder", this.lang, "");
    momDispatchOrderDetailMomDispatchOrderDetailDispatchOrderIdFinishedNum04192d9b79pmTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    reportingEquipment_d0639be3_524e_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_NumericBox/reportingEquipment_d0639be3_524e/placeHolder", this.lang, "");
    reportingEquipmentD0639be3524eTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 0,
    }
    productionLineInfo_ecbc306f_cp03_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_TextBox/productionLineInfo_ecbc306f_cp03/placeHolder", this.lang, "");
    productionLineName_375c4167_dp5h_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_TextBox/productionLineName_375c4167_dp5h/placeHolder", this.lang, "");
    productionLineId_fe15a0d6_jpn7_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_TextBox/productionLineId_fe15a0d6_jpn7/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName_901f395b_lfb6_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName_901f395b_lfb6/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber_b2bde697_712v_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber_b2bde697_712v/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName_938eac65_yscc_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName_938eac65_yscc/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber_5650d396_3b2h_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber_5650d396_3b2h/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName_10d3b501_oe2q_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName_10d3b501_oe2q/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber_a220e3b2_anuz_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber_a220e3b2_anuz/placeHolder", this.lang, "");
    executeProcess_48bf4863_kz2t_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_TextBox/executeProcess_48bf4863_kz2t/placeHolder", this.lang, "");
    momCompletedQuantNo_142ffdd9_8v1c_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_TextBox/momCompletedQuantNo_142ffdd9_8v1c/placeHolder", this.lang, "");
    momBinBarCode_f49fab7f_w4wn_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_TextBox/momBinBarCode_f49fab7f_w4wn/placeHolder", this.lang, "");
    uuid_15839eb7_pmk6_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_modalcontainer_7725_reportdevicecon_TextBox/uuid_15839eb7_pmk6/placeHolder", this.lang, "");
}