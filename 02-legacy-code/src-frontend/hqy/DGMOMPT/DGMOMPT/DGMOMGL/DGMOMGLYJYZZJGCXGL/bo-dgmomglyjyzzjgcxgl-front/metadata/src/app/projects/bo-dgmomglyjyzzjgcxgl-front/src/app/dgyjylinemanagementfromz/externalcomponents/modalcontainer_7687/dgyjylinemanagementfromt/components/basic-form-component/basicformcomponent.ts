
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';

import { FocusInvalidService } from '@farris/command-services';

import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementRepository } from '../../models/dgyjylinemanagementrepository';
import { Modalcontainer7687dgyjylinemanagementfromtLangService } from '../../lang/lang-pipe';

import { Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DgYjylineManagementFromT-hs1l-component_dgyjylinemanagementfromt_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer7687dgyjylinemanagementfromtDgYjylineManagementRepository },
        Modalcontainer7687dgyjylinemanagementfromtLangService,
        { provide: NAMESPACE, useValue: 'DgYjylineManagementFromT-hs1l-component_dgyjylinemanagementfromt' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
]
})
export class Modalcontainer7687dgyjylinemanagementfromtBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m')
    momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m: LookupGridComponent;
            
    @ViewChild('momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph')
    momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer7687dgyjylinemanagementfromtBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer7687dgyjylinemanagementfromtLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
        private componentManagerService: ComponentManagerService,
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
        this.componentManagerService.appendControl('momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m', this.momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m);
        this.componentManagerService.appendControl('momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph', this.momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph);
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
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_Section/basic-form-section/mainTitle", this.lang, "基本信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomWorkCenterNameMomWorkCenterNameMomWorkCenterName41758bd7468mDialogTitle = this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_LookupEdit/momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m/dialogTitle", this.lang, "");
    momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m_PlaceHolder = this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_LookupEdit/momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m/placeHolder", this.lang, "");
    momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468mQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomStoreMomStoreMomReservoirAreaName8f1fd10ah4phDialogTitle = this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_LookupEdit/momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph/dialogTitle", this.lang, "");
    momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph_PlaceHolder = this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_LookupEdit/momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph/placeHolder", this.lang, "");
    momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4phQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momProductionType_ac9bd51a_wah9EnumData = [
        {
            "name": this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionType_ac9bd51a_wah9/enumData/0", this.lang, "连续生产"),
            "value": "0"
        },
        {
            "name": this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionType_ac9bd51a_wah9/enumData/1", this.lang, "不连续生产"),
            "value": "1"
        }
    ];
    momProductionType_ac9bd51a_wah9_PlaceHolder = this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionType_ac9bd51a_wah9/placeHolder", this.lang, "");
    momLineMethod_8a1b0be4_srxeEnumData = [
        {
            "name": this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineMethod_8a1b0be4_srxe/enumData/0", this.lang, "手动"),
            "value": "0"
        },
        {
            "name": this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineMethod_8a1b0be4_srxe/enumData/1", this.lang, "自动"),
            "value": "1"
        }
    ];
    momLineMethod_8a1b0be4_srxe_PlaceHolder = this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineMethod_8a1b0be4_srxe/placeHolder", this.lang, "");
    momLineType_da218704_bnivEnumData = [
        {
            "name": this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineType_da218704_bniv/enumData/1", this.lang, "备料设备"),
            "value": "1"
        },
        {
            "name": this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineType_da218704_bniv/enumData/2", this.lang, "对接焊设备"),
            "value": "2"
        },
        {
            "name": this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineType_da218704_bniv/enumData/3", this.lang, "弯管设备"),
            "value": "3"
        },
        {
            "name": this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineType_da218704_bniv/enumData/4", this.lang, "装配设备"),
            "value": "4"
        }
    ];
    momLineType_da218704_bniv_PlaceHolder = this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineType_da218704_bniv/placeHolder", this.lang, "");
    momFeature_7d19d85e_0ib6EnumData = [
        {
            "name": this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momFeature_7d19d85e_0ib6/enumData/0", this.lang, "没有特殊处理"),
            "value": "0"
        },
        {
            "name": this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momFeature_7d19d85e_0ib6/enumData/1", this.lang, "代表在0.5-1M 时先切第一段"),
            "value": "1"
        },
        {
            "name": this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momFeature_7d19d85e_0ib6/enumData/2", this.lang, "代表切完后再完全其他工序"),
            "value": "2"
        }
    ];
    momFeature_7d19d85e_0ib6_PlaceHolder = this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momFeature_7d19d85e_0ib6/placeHolder", this.lang, "");
    momProductionlinebpan_cb09f20b_kvbpEnumData = [
        {
            "name": this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionlinebpan_cb09f20b_kvbp/enumData/0", this.lang, "5跨"),
            "value": "0"
        },
        {
            "name": this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionlinebpan_cb09f20b_kvbp/enumData/1", this.lang, "7跨"),
            "value": "1"
        }
    ];
    momProductionlinebpan_cb09f20b_kvbp_PlaceHolder = this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionlinebpan_cb09f20b_kvbp/placeHolder", this.lang, "");
    momIsSawing_20fd8fc7_uq8kEnumData = [
        {
            "name": this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momIsSawing_20fd8fc7_uq8k/enumData/0", this.lang, "是"),
            "value": "0"
        },
        {
            "name": this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momIsSawing_20fd8fc7_uq8k/enumData/1", this.lang, "否"),
            "value": "1"
        }
    ];
    momIsSawing_20fd8fc7_uq8k_PlaceHolder = this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momIsSawing_20fd8fc7_uq8k/placeHolder", this.lang, "");
    momSawingOnelength_0d4d880b_lg0cEnumData = [
        {
            "name": this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momSawingOnelength_0d4d880b_lg0c/enumData/0", this.lang, "是"),
            "value": "0"
        },
        {
            "name": this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momSawingOnelength_0d4d880b_lg0c/enumData/1", this.lang, "否"),
            "value": "1"
        }
    ];
    momSawingOnelength_0d4d880b_lg0c_PlaceHolder = this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momSawingOnelength_0d4d880b_lg0c/placeHolder", this.lang, "");
    workshopCode_d271f54f_x8a2EnumData = [
        {
            "name": this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/workshopCode_d271f54f_x8a2/enumData/0", this.lang, "A102"),
            "value": "0"
        },
        {
            "name": this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/workshopCode_d271f54f_x8a2/enumData/1", this.lang, "A102_2"),
            "value": "1"
        }
    ];
    workshopCode_d271f54f_x8a2_PlaceHolder = this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_EnumField/workshopCode_d271f54f_x8a2/placeHolder", this.lang, "");
    momLineCode_6bd0d227_ihes_PlaceHolder = this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_TextBox/momLineCode_6bd0d227_ihes/placeHolder", this.lang, "");
    momLineName_51b34e7a_2afc_PlaceHolder = this.langService.transform("modalcontainer_7687_dgyjylinemanagementfromt_TextBox/momLineName_51b34e7a_2afc/placeHolder", this.lang, "");
}