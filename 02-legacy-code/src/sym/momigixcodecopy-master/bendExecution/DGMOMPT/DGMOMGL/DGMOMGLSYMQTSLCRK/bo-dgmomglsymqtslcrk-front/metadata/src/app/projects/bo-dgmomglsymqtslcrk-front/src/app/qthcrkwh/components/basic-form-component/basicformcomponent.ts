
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

import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { BasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { DGMOMGLLJJCKGLSLCRKRepository } from '../../models/dgmomglljjckglslcrkrepository';
import { LangService } from '../../lang/lang-pipe';

import { BasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { BasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { momAssignmentGroupLookupPickingHandler } from '../../viewmodels/handlers/momassignmentgrouplookuppickinghandler';
import { QTHCRKWHFrmControllerService as QTHCRKWHFrmControllerService1 } from '../../services/qthcrkwh_frm_controller';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLLJJCKGLSLCRKRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: BasicFormViewmodelForm },
        { provide: UIState, useClass: BasicFormViewmodelUIState },
        QTHCRKWHFrmControllerService1,
        { provide: ViewModel, useClass: BasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momAssignmentGroupLookupPickingHandler, multi: true },
        ]
})
export class BasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momWarehouse_MomWarehouse_MomWarehouseName_38a5a28d_dm28')
    momWarehouse_MomWarehouse_MomWarehouseName_38a5a28d_dm28: LookupGridComponent;
            
    @ViewChild('momApplicant_3b98953c_3u1r')
    momApplicant_3b98953c_3u1r: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: BasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: LangService,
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
        super.ngAfterViewInit();
        this.componentManagerService.appendControl('momWarehouse_MomWarehouse_MomWarehouseName_38a5a28d_dm28', this.momWarehouse_MomWarehouse_MomWarehouseName_38a5a28d_dm28);
        this.componentManagerService.appendControl('momApplicant_3b98953c_3u1r', this.momApplicant_3b98953c_3u1r);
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
    SectionbasicformsectionMainTitle = this.langService.transform("Section/basic-form-section/mainTitle", this.lang, "基本信息");
    SectionbasicformsectionSubTitle = this.langService.transform("Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomWarehouseMomWarehouseMomWarehouseName38a5a28ddm28DialogTitle = this.langService.transform("LookupEdit/momWarehouse_MomWarehouse_MomWarehouseName_38a5a28d_dm28/dialogTitle", this.lang, "");
    momWarehouse_MomWarehouse_MomWarehouseName_38a5a28d_dm28_PlaceHolder = this.langService.transform("LookupEdit/momWarehouse_MomWarehouse_MomWarehouseName_38a5a28d_dm28/placeHolder", this.lang, "");
    momWarehouse_MomWarehouse_MomWarehouseName_38a5a28d_dm28QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomApplicant3b98953c3u1rDialogTitle = this.langService.transform("LookupEdit/momApplicant_3b98953c_3u1r/dialogTitle", this.lang, "");
    momApplicant_3b98953c_3u1r_PlaceHolder = this.langService.transform("LookupEdit/momApplicant_3b98953c_3u1r/placeHolder", this.lang, "");
    momApplicant_3b98953c_3u1rQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momDocumentTime_0a6e844b_jybw_PlaceHolder = this.langService.transform("DateBox/momDocumentTime_0a6e844b_jybw/placeHolder", this.lang, "");
    momDocumentType_032e4038_rx05EnumData = [
        {
            "name": this.langService.transform("EnumField/momDocumentType_032e4038_rx05/enumData/7", this.lang, "其他入库"),
            "value": "7"
        }
    ];
    momDocumentType_032e4038_rx05_PlaceHolder = this.langService.transform("EnumField/momDocumentType_032e4038_rx05/placeHolder", this.lang, "");
    momNumber_576412d1_vxkm_PlaceHolder = this.langService.transform("TextBox/momNumber_576412d1_vxkm/placeHolder", this.lang, "");
}